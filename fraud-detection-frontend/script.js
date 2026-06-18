document.getElementById("txnForm").addEventListener("submit", function (e) {
  e.preventDefault();

  // Show loading and clear old result
  document.getElementById("loading").style.display = "block";
  document.getElementById("result").innerHTML = "";

  const data = {
    user_id: document.getElementById("userId").value,
    amount: document.getElementById("amount").value,
    payment_method: document.getElementById("paymentMethod").value,
    location: document.getElementById("location").value
  };

  fetch("http://localhost:5000/predict", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  })
    .then(response => response.json())
    .then(result => {

      // Hide loading
      document.getElementById("loading").style.display = "none";

      const resultDiv = document.getElementById("result");
      resultDiv.className = "";

      const isFraud = result.fraud_score > 70;
      const statusText = isFraud ? "❌ Fraud Detected" : "✅ Transaction Safe";
      const meterColor = isFraud ? "#dc3545" : "#28a745";

      resultDiv.classList.add(isFraud ? "fraud" : "safe");

      resultDiv.innerHTML = `
        <h3>${statusText}</h3>
        <p><strong>Fraud Score:</strong> ${result.fraud_score}%</p>

        <div class="meter">
          <div class="meter-fill" style="width:${result.fraud_score}%; background:${meterColor};"></div>
        </div>

        <p><strong>AI Explanation:</strong><br>${result.reason}</p>
      `;
    })
    .catch(err => {
      document.getElementById("loading").style.display = "none";
      alert("Backend not responding");
      console.error(err);
    });
});
