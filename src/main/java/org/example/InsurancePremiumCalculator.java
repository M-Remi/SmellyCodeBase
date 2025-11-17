package org.example;


import java.util.*;
import java.time.*;

/**
 * Insurance Premium Calculator with extremely high cyclomatic complexity
 * This code demonstrates poor design with nested conditionals and multiple decision points
 */

public class InsurancePremiumCalculator {

    /**
     * Calculate insurance premium - CYCLOMATIC COMPLEXITY: ~150+
     * This method has way too many decision points and nested conditionals
     */
    public double calculatePremium(
            String customerType,
            int age,
            String gender,
            String maritalStatus,
            String occupation,
            String location,
            String vehicleType,
            int vehicleAge,
            String vehicleMake,
            double vehicleValue,
            int accidentHistory,
            int trafficViolations,
            int yearsLicensed,
            boolean hasAntiTheft,
            boolean hasAirbags,
            boolean hasABS,
            int annualMileage,
            String coverageType,
            int deductible,
            boolean hasMultiplePolicies,
            int creditScore,
            String educationLevel,
            boolean isHomeowner,
            int numberOfVehicles,
            String parkingLocation,
            boolean hasTeenDriver,
            int claimsLastYear,
            String previousInsurer,
            boolean hadContinuousCoverage,
            String drivingCourse,
            boolean militaryService
    ) {
        double basePremium = 1000.0;
        double premium = basePremium;

        // Customer Type evaluation
        if (customerType.equals("new")) {
            premium *= 1.2;
            if (age < 25) {
                premium *= 1.5;
                if (gender.equals("male")) {
                    premium *= 1.3;
                    if (maritalStatus.equals("single")) {
                        premium *= 1.2;
                        if (occupation.equals("student")) {
                            premium *= 1.1;
                        } else if (occupation.equals("delivery_driver")) {
                            premium *= 1.4;
                        } else if (occupation.equals("sales")) {
                            premium *= 1.15;
                        }
                    } else if (maritalStatus.equals("married")) {
                        premium *= 0.95;
                    } else if (maritalStatus.equals("divorced")) {
                        premium *= 1.05;
                    }
                } else if (gender.equals("female")) {
                    premium *= 1.1;
                    if (maritalStatus.equals("single")) {
                        premium *= 1.15;
                    } else if (maritalStatus.equals("married")) {
                        premium *= 0.9;
                    }
                }
            } else if (age >= 25 && age < 35) {
                premium *= 1.1;
                if (gender.equals("male")) {
                    if (maritalStatus.equals("single")) {
                        premium *= 1.15;
                    } else {
                        premium *= 0.95;
                    }
                } else {
                    if (maritalStatus.equals("single")) {
                        premium *= 1.1;
                    } else {
                        premium *= 0.9;
                    }
                }
            } else if (age >= 35 && age < 50) {
                premium *= 0.95;
                if (occupation.equals("teacher")) {
                    premium *= 0.9;
                } else if (occupation.equals("engineer")) {
                    premium *= 0.92;
                } else if (occupation.equals("doctor")) {
                    premium *= 0.88;
                } else if (occupation.equals("construction")) {
                    premium *= 1.1;
                }
            } else if (age >= 50 && age < 65) {
                premium *= 0.9;
                if (occupation.equals("retired")) {
                    premium *= 0.85;
                } else if (occupation.equals("executive")) {
                    premium *= 0.95;
                }
            } else if (age >= 65) {
                premium *= 1.05;
                if (age > 75) {
                    premium *= 1.15;
                    if (age > 80) {
                        premium *= 1.25;
                    }
                }
            }
        } else if (customerType.equals("existing")) {
            premium *= 0.95;
            if (yearsLicensed > 10) {
                premium *= 0.9;
                if (yearsLicensed > 20) {
                    premium *= 0.85;
                    if (yearsLicensed > 30) {
                        premium *= 0.8;
                    }
                }
            }
        } else if (customerType.equals("returning")) {
            premium *= 1.05;
            if (previousInsurer.equals("competitor_a")) {
                premium *= 0.98;
            } else if (previousInsurer.equals("competitor_b")) {
                premium *= 0.97;
            } else if (previousInsurer.equals("competitor_c")) {
                premium *= 0.96;
            }
        }

        // Location-based evaluation
        if (location.equals("urban")) {
            premium *= 1.3;
            if (parkingLocation.equals("street")) {
                premium *= 1.2;
                if (!hasAntiTheft) {
                    premium *= 1.15;
                }
            } else if (parkingLocation.equals("garage")) {
                premium *= 0.9;
                if (hasAntiTheft) {
                    premium *= 0.85;
                }
            } else if (parkingLocation.equals("driveway")) {
                premium *= 1.05;
            }
        } else if (location.equals("suburban")) {
            premium *= 1.1;
            if (parkingLocation.equals("garage")) {
                premium *= 0.95;
            } else if (parkingLocation.equals("street")) {
                premium *= 1.1;
            }
        } else if (location.equals("rural")) {
            premium *= 0.9;
            if (annualMileage > 30000) {
                premium *= 1.2;
            } else if (annualMileage > 20000) {
                premium *= 1.1;
            }
        }

        // Vehicle type and age evaluation
        if (vehicleType.equals("sedan")) {
            premium *= 1.0;
            if (vehicleAge < 3) {
                premium *= 1.1;
                if (vehicleValue > 50000) {
                    premium *= 1.3;
                    if (vehicleValue > 80000) {
                        premium *= 1.5;
                    }
                } else if (vehicleValue > 30000) {
                    premium *= 1.15;
                }
            } else if (vehicleAge >= 3 && vehicleAge < 7) {
                premium *= 0.95;
            } else if (vehicleAge >= 7) {
                premium *= 0.85;
                if (vehicleAge > 10) {
                    premium *= 0.8;
                    if (vehicleAge > 15) {
                        premium *= 0.75;
                    }
                }
            }
        } else if (vehicleType.equals("suv")) {
            premium *= 1.2;
            if (vehicleMake.equals("luxury_brand")) {
                premium *= 1.4;
                if (vehicleValue > 70000) {
                    premium *= 1.5;
                }
            } else if (vehicleMake.equals("economy_brand")) {
                premium *= 1.1;
            }
        } else if (vehicleType.equals("sports_car")) {
            premium *= 1.8;
            if (age < 30) {
                premium *= 1.5;
                if (age < 25) {
                    premium *= 1.7;
                }
            }
            if (vehicleValue > 100000) {
                premium *= 2.0;
            }
        } else if (vehicleType.equals("truck")) {
            premium *= 1.3;
            if (occupation.equals("construction")) {
                premium *= 1.2;
            } else if (occupation.equals("farmer")) {
                premium *= 1.1;
            }
        } else if (vehicleType.equals("motorcycle")) {
            premium *= 1.6;
            if (age < 30) {
                premium *= 1.8;
            }
            if (vehicleAge < 5) {
                premium *= 1.3;
            }
        } else if (vehicleType.equals("electric")) {
            premium *= 0.95;
            if (vehicleMake.equals("tesla")) {
                premium *= 1.2;
            } else if (vehicleMake.equals("nissan")) {
                premium *= 0.9;
            }
        }

        // Safety features evaluation
        if (hasAirbags) {
            premium *= 0.95;
            if (hasABS) {
                premium *= 0.93;
                if (hasAntiTheft) {
                    premium *= 0.9;
                }
            }
        } else {
            premium *= 1.15;
            if (!hasABS) {
                premium *= 1.2;
                if (!hasAntiTheft) {
                    premium *= 1.25;
                }
            }
        }

        // Driving history evaluation
        if (accidentHistory == 0) {
            premium *= 0.9;
            if (trafficViolations == 0) {
                premium *= 0.85;
                if (yearsLicensed > 5) {
                    premium *= 0.8;
                    if (yearsLicensed > 10) {
                        premium *= 0.75;
                    }
                }
            } else if (trafficViolations == 1) {
                premium *= 0.95;
            } else if (trafficViolations == 2) {
                premium *= 1.1;
            } else if (trafficViolations >= 3) {
                premium *= 1.3;
                if (trafficViolations > 5) {
                    premium *= 1.5;
                }
            }
        } else if (accidentHistory == 1) {
            premium *= 1.2;
            if (trafficViolations > 0) {
                premium *= 1.15;
                if (trafficViolations > 2) {
                    premium *= 1.25;
                }
            }
        } else if (accidentHistory == 2) {
            premium *= 1.4;
            if (trafficViolations > 0) {
                premium *= 1.2;
            }
        } else if (accidentHistory >= 3) {
            premium *= 1.8;
            if (accidentHistory > 4) {
                premium *= 2.0;
                if (accidentHistory > 5) {
                    premium *= 2.5;
                }
            }
        }

        // Annual mileage evaluation
        if (annualMileage < 5000) {
            premium *= 0.9;
        } else if (annualMileage >= 5000 && annualMileage < 10000) {
            premium *= 0.95;
        } else if (annualMileage >= 10000 && annualMileage < 15000) {
            premium *= 1.0;
        } else if (annualMileage >= 15000 && annualMileage < 20000) {
            premium *= 1.1;
        } else if (annualMileage >= 20000 && annualMileage < 30000) {
            premium *= 1.2;
        } else if (annualMileage >= 30000) {
            premium *= 1.4;
            if (annualMileage > 40000) {
                premium *= 1.6;
                if (annualMileage > 50000) {
                    premium *= 1.8;
                }
            }
        }

        // Coverage type evaluation
        if (coverageType.equals("liability_only")) {
            premium *= 0.5;
        } else if (coverageType.equals("collision")) {
            premium *= 0.8;
            if (deductible >= 1000) {
                premium *= 0.9;
                if (deductible >= 2000) {
                    premium *= 0.85;
                }
            } else if (deductible >= 500) {
                premium *= 0.95;
            } else if (deductible < 500) {
                premium *= 1.1;
            }
        } else if (coverageType.equals("comprehensive")) {
            premium *= 1.0;
            if (deductible >= 1000) {
                premium *= 0.92;
            } else if (deductible < 500) {
                premium *= 1.15;
            }
        } else if (coverageType.equals("full_coverage")) {
            premium *= 1.3;
            if (deductible >= 1000) {
                premium *= 0.95;
            }
        }

        // Credit score evaluation
        if (creditScore >= 750) {
            premium *= 0.85;
            if (creditScore >= 800) {
                premium *= 0.8;
            }
        } else if (creditScore >= 700) {
            premium *= 0.9;
        } else if (creditScore >= 650) {
            premium *= 1.0;
        } else if (creditScore >= 600) {
            premium *= 1.1;
        } else if (creditScore < 600) {
            premium *= 1.3;
            if (creditScore < 550) {
                premium *= 1.5;
                if (creditScore < 500) {
                    premium *= 1.8;
                }
            }
        }

        // Education level evaluation
        if (educationLevel.equals("high_school")) {
            premium *= 1.05;
        } else if (educationLevel.equals("bachelors")) {
            premium *= 0.95;
        } else if (educationLevel.equals("masters")) {
            premium *= 0.9;
        } else if (educationLevel.equals("doctorate")) {
            premium *= 0.85;
        }

        // Homeownership evaluation
        if (isHomeowner) {
            premium *= 0.9;
            if (numberOfVehicles > 1) {
                premium *= 0.95;
                if (numberOfVehicles > 2) {
                    premium *= 0.92;
                }
            }
        } else {
            premium *= 1.05;
        }

        // Multiple policies discount
        if (hasMultiplePolicies) {
            premium *= 0.85;
            if (numberOfVehicles > 2) {
                premium *= 0.8;
            }
        }

        // Teen driver surcharge
        if (hasTeenDriver) {
            premium *= 1.5;
            if (numberOfVehicles == 1) {
                premium *= 1.3;
            }
        }

        // Claims history
        if (claimsLastYear == 0) {
            premium *= 0.95;
        } else if (claimsLastYear == 1) {
            premium *= 1.15;
        } else if (claimsLastYear == 2) {
            premium *= 1.3;
        } else if (claimsLastYear >= 3) {
            premium *= 1.6;
            if (claimsLastYear > 4) {
                premium *= 2.0;
            }
        }

        // Continuous coverage
        if (hadContinuousCoverage) {
            premium *= 0.92;
        } else {
            premium *= 1.15;
        }

        // Driving course discount
        if (drivingCourse.equals("defensive_driving")) {
            premium *= 0.93;
        } else if (drivingCourse.equals("advanced_driving")) {
            premium *= 0.9;
        } else if (drivingCourse.equals("teen_driver_course")) {
            if (hasTeenDriver) {
                premium *= 0.95;
            }
        }

        // Military service discount
        if (militaryService) {
            premium *= 0.88;
        }

        return premium;
    }

    /**
     * Process insurance claim - CYCLOMATIC COMPLEXITY: ~80+
     */
    public String processClaimStatus(
            String claimType,
            double claimAmount,
            String accidentType,
            boolean policeReportFiled,
            int daysToReport,
            String weatherConditions,
            boolean atFault,
            int witnesses,
            boolean hasPhotos,
            boolean hasVideo,
            String damageLevel,
            boolean medicalInjury,
            int daysOfWork,
            String previousClaimsCount
    ) {
        String status = "PENDING";

        if (claimType.equals("collision")) {
            if (atFault) {
                if (claimAmount < 5000) {
                    if (policeReportFiled) {
                        if (daysToReport <= 2) {
                            status = "APPROVED";
                        } else if (daysToReport <= 7) {
                            status = "UNDER_REVIEW";
                        } else {
                            status = "ADDITIONAL_INFO_NEEDED";
                        }
                    } else {
                        if (claimAmount < 2000) {
                            status = "APPROVED";
                        } else {
                            status = "DOCUMENTATION_REQUIRED";
                        }
                    }
                } else if (claimAmount < 15000) {
                    if (policeReportFiled && hasPhotos) {
                        if (witnesses > 0) {
                            status = "APPROVED";
                        } else {
                            status = "UNDER_REVIEW";
                        }
                    } else {
                        status = "ADDITIONAL_INFO_NEEDED";
                    }
                } else {
                    if (policeReportFiled && hasPhotos && hasVideo) {
                        status = "UNDER_REVIEW";
                    } else {
                        status = "DOCUMENTATION_REQUIRED";
                    }
                }
            } else {
                if (claimAmount < 10000) {
                    if (policeReportFiled) {
                        status = "APPROVED";
                    } else {
                        if (hasPhotos && witnesses > 0) {
                            status = "APPROVED";
                        } else {
                            status = "UNDER_REVIEW";
                        }
                    }
                } else {
                    status = "UNDER_REVIEW";
                }
            }
        } else if (claimType.equals("comprehensive")) {
            if (accidentType.equals("theft")) {
                if (policeReportFiled) {
                    if (daysToReport <= 1) {
                        status = "APPROVED";
                    } else if (daysToReport <= 3) {
                        status = "UNDER_REVIEW";
                    } else {
                        status = "DENIED";
                    }
                } else {
                    status = "DENIED";
                }
            } else if (accidentType.equals("vandalism")) {
                if (policeReportFiled && hasPhotos) {
                    status = "APPROVED";
                } else {
                    status = "DOCUMENTATION_REQUIRED";
                }
            } else if (accidentType.equals("weather")) {
                if (weatherConditions.equals("hail")) {
                    status = "APPROVED";
                } else if (weatherConditions.equals("flood")) {
                    if (claimAmount < 20000) {
                        status = "APPROVED";
                    } else {
                        status = "UNDER_REVIEW";
                    }
                }
            }
        } else if (claimType.equals("liability")) {
            if (medicalInjury) {
                if (claimAmount < 50000) {
                    if (policeReportFiled && witnesses > 1) {
                        status = "UNDER_REVIEW";
                    } else {
                        status = "INVESTIGATION_REQUIRED";
                    }
                } else {
                    status = "INVESTIGATION_REQUIRED";
                }
            } else {
                if (claimAmount < 10000) {
                    status = "UNDER_REVIEW";
                } else {
                    status = "INVESTIGATION_REQUIRED";
                }
            }
        }

        // Previous claims impact
        if (previousClaimsCount.equals("none")) {
            // No penalty
        } else if (previousClaimsCount.equals("one")) {
            if (status.equals("APPROVED")) {
                status = "UNDER_REVIEW";
            }
        } else if (previousClaimsCount.equals("two_or_more")) {
            if (status.equals("APPROVED")) {
                status = "UNDER_REVIEW";
            } else if (status.equals("UNDER_REVIEW")) {
                status = "INVESTIGATION_REQUIRED";
            }
        }

        return status;
    }

    public static void main(String[] args) {
        InsurancePremiumCalculator calculator = new InsurancePremiumCalculator();

        double premium = calculator.calculatePremium(
                "new", 22, "male", "single", "student", "urban",
                "sports_car", 2, "luxury_brand", 75000, 1, 2, 3,
                false, true, true, 15000, "full_coverage", 500,
                false, 650, "bachelors", false, 1, "street",
                false, 0, "none", true, "none", false
        );

        System.out.println("Calculated Premium: $" + String.format("%.2f", premium));

        String claimStatus = calculator.processClaimStatus(
                "collision", 8000, "accident", true, 1,
                "clear", true, 2, true, false, "moderate",
                false, 0, "none"
        );

        System.out.println("Claim Status: " + claimStatus);

        System.out.println("\n=== CYCLOMATIC COMPLEXITY ISSUES ===");
        System.out.println("- calculatePremium() has 150+ decision points");
        System.out.println("- Deeply nested conditionals (up to 6-7 levels)");
        System.out.println("- Nearly impossible to test all paths");
        System.out.println("- Very difficult to maintain and debug");
        System.out.println("- High risk of bugs in edge cases");
    }
}