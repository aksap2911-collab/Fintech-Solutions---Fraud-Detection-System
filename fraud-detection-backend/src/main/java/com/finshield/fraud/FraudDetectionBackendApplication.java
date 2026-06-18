package com.finshield.fraud;

import com.finshield.fraud.entity.ReportedUpi;
import com.finshield.fraud.entity.UserStats;
import com.finshield.fraud.repository.ReportedUpiRepository;
import com.finshield.fraud.repository.UserStatsRepository;
import com.finshield.fraud.entity.Transaction;
import com.finshield.fraud.repository.TransactionRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class FraudDetectionBackendApplication {

	@Autowired
	private UserStatsRepository userStatsRepository;

	@Autowired
	private ReportedUpiRepository reportedUpiRepository;

	@Autowired
	private TransactionRepository transactionRepository;

	public static void main(String[] args) {
		SpringApplication.run(FraudDetectionBackendApplication.class, args);
	}

	@PostConstruct
	public void initData() {
		// Clear existing data to avoid duplicates
		userStatsRepository.deleteAll();
		reportedUpiRepository.deleteAll();
		transactionRepository.deleteAll();

		// 30 UserStats samples (3 months historical patterns)
		List<UserStats> userStatsList = Arrays.asList(
				createUserStats("U709", 2455.43, 1443.27, "Bangalore", 0, 23),
				createUserStats("U493", 2753.59, 1348.97, "Mumbai", 0, 23),
				createUserStats("U239", 2374.73, 1364.42, "Secunderabad", 0, 23),
				createUserStats("U479", 2421.36, 1410.89, "Mumbai", 0, 23),
				createUserStats("U421", 2313.72, 1476.81, "Mumbai", 0, 23),
				createUserStats("U973", 2253.24, 1345.98, "Delhi", 1, 23),
				createUserStats("U882", 2427.44, 1322.51, "USA", 0, 23),
				createUserStats("U249", 2643.71, 1427.01, "Hyderabad", 0, 23),
				createUserStats("U637", 2550.1, 1329.61, "UK", 0, 23),
				createUserStats("U126", 2479.4, 1292.92, "Mumbai", 0, 23),
				createUserStats("U974", 2755.72, 1553.14, "Warangal", 0, 23),
				createUserStats("U432", 2809.25, 1472.64, "Secunderabad", 0, 23),
				createUserStats("U251", 2331.37, 1476.4, "Russia", 1, 23),
						createUserStats("U968", 2616.99, 1398.32, "Mumbai", 0, 23),
						createUserStats("U337", 2421.38, 1518.51, "pursia", 0, 23),
						createUserStats("U226", 2412.77, 1456.58, "Bangalore", 0, 23),
						createUserStats("U758", 2314.09, 1459.39, "HongKong", 0, 22),
						createUserStats("U161", 2172.96, 1397.26, "Mumbai", 0, 23),
						createUserStats("U494", 2551.95, 1453.59, "Nigeria", 0, 22),
						createUserStats("U854", 2277.53, 1242.76, "Bangalore", 0, 23),
						createUserStats("U604", 2760.82, 1443.43, "Dubai", 0, 23),
						createUserStats("U380", 2953.68, 1292.0, "Bangalore", 1, 23),
						createUserStats("U909", 2307.12, 1418.83, "Pakistan", 0, 23),
						createUserStats("U346", 2697.73, 1353.06, "Hyderabad", 0, 23),
						createUserStats("U568", 2947.72, 1299.06, "Hyderabad", 0, 23),
						createUserStats("U118", 2675.56, 1530.53, "India", 0, 23),
						createUserStats("U737", 2449.43, 1354.38, "Saudi Arabia", 0, 23),
						createUserStats("U358", 2775.34, 1461.92, "Mumbai", 0, 23),
						createUserStats("U137", 2599.55, 1514.37, "Secunderabad", 0, 23),
						createUserStats("U123", 500.0, 200.0, "Hyderabad", 9, 21)  // Original sample
				);
				userStatsRepository.saveAll(userStatsList);

				// 20 ReportedUpi scam samples
				List<ReportedUpi> reportedUpiList = Arrays.asList(
						createReportedUpi("scam@scamalert", 32, 4.81),
						createReportedUpi("fraud@paytm", 34, 1.92),
						createReportedUpi("test@paytm", 5, 1.29),
						createReportedUpi("test@gpay", 35, 2.79),
						createReportedUpi("test@phonepe", 50, 4.08),
						createReportedUpi("fake@paytm", 39, 3.24),
						createReportedUpi("scam@paytm", 32, 3.1),
						createReportedUpi("fraud@scamalert", 37, 2.49),
						createReportedUpi("fraud@axis", 21, 3.41),
						createReportedUpi("scam@phonepe", 35, 2.66),
						createReportedUpi("scam@hdfc", 47, 2.99),
						createReportedUpi("test@scamalert", 20, 4.5),
						createReportedUpi("scam@hdfc", 16, 4.93),
						createReportedUpi("fraud@scamalert", 39, 4.56),
						createReportedUpi("fraud@hdfc", 9, 3.97),
						createReportedUpi("fraud@phonepe", 42, 4.23),
						createReportedUpi("test@paytm", 42, 3.33),
						createReportedUpi("scam@axis", 26, 5.0),
						createReportedUpi("test@gpay", 13, 4.08),
						createReportedUpi("scam@phonepe", 42, 2.18)
				);
				reportedUpiRepository.saveAll(reportedUpiList);

				System.out.println("✅ Initialized 30 UserStats + 20 ReportedUpi samples successfully!");
			}

			// Helper methods - ALL ERRORS FIXED
			private UserStats createUserStats(String userId, double avgAmount, double stdAmount,
											  String usualCity, int usualHourStart, int usualHourEnd) {
				UserStats stats = new UserStats();
				stats.setUserId(userId);
				stats.setAvgAmount(avgAmount);
				stats.setStdAmount(stdAmount);
				stats.setUsualCity(usualCity);
				stats.setUsualHourStart(usualHourStart);
				stats.setUsualHourEnd(usualHourEnd);
				return stats;
			}

			private ReportedUpi createReportedUpi(String upiId, int reportCount, double scamScore) {
				ReportedUpi upi = new ReportedUpi();
				upi.setUpiId(upiId);
				upi.setReportCount(reportCount);
				upi.setScamScore(scamScore);
				return upi;
			}
		}
