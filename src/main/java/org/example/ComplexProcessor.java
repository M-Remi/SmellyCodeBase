package org.example;

import java.util.*;

public class ComplexProcessor {

    private RuleEngine ruleEngine = new RuleEngine();

    // HIGH complexity: loops, nested conditions, and method calls
    public void processBatch(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch1(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch2(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch3(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch4(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch5(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch6(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch7(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch8(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch9(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
    public void processBatch10(List<Map<String, String>> jobs) {
        int count = 0;
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }
        for (Map<String, String> job : jobs) {
            boolean ok = ruleEngine.evaluateRules(job);

            if (ok) {
                String mode = job.getOrDefault("mode", "default");
                switch (mode) {
                    case "retry":
                        for (int i = 0; i < 3; i++) {
                            if (Math.random() > 0.7) {
                                System.out.println("Retry succeeded for job " + count);
                                break;
                            } else if (i == 2) {
                                System.out.println("Final retry failed for job " + count);
                            }
                        }
                        break;
                    case "normal":
                        if (job.containsKey("priority")) {
                            int p = Integer.parseInt(job.get("priority"));
                            if (p > 5 && p < 10) {
                                System.out.println("Processing high-priority job " + count);
                            } else if (p >= 10) {
                                System.out.println("Critical job " + count);
                            } else {
                                System.out.println("Standard job " + count);
                            }
                        } else {
                            System.out.println("Normal job, no priority");
                        }
                        break;
                    default:
                        if (job.containsKey("debug") && job.get("debug").equals("true")) {
                            System.out.println("Debug mode for job " + count);
                        } else {
                            System.out.println("Unknown mode, skipped job " + count);
                        }
                        break;
                }
            } else {
                if (job.containsKey("failFast") && job.get("failFast").equals("true")) {
                    System.out.println("Fail-fast triggered at job " + count);
                    break;
                } else {
                    System.out.println("Skipping invalid job " + count);
                }
            }
            count++;
        }

    }
}
