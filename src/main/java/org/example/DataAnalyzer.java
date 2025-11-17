package org.example;

import java.util.*;

public class DataAnalyzer {

    // HIGH CYCLIC COMPLEXITY: deeply nested logic and many decisions
    public String analyzeData(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }

    public String analyzeData1(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData2(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData3(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData4(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData5(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData6(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData7(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData8(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    public String analyzeData9(List<Integer> data, String mode) {
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";

        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
        if (data == null || data.isEmpty()) {
            return "No data";
        }
        int sum = 0;
        for (int value : data) {
            if (value < 0) {
                if (mode.equals("strict")) {
                    return "Invalid negative value";
                } else if (mode.equals("lenient")) {
                    value = Math.abs(value);
                } else if (mode.equals("ignore")) {
                    continue;
                } else {
                    if (value == 0) {
                        System.out.println("Zero value ignored");
                    } else {
                        value = value + 1;
                    }
                }
            } else if (value == 0) {
                if (mode.equals("boost")) {
                    value = 10;
                } else {
                    value = 1;
                }
            } else if (value > 100) {
                if (mode.equals("strict")) {
                    value = 100;
                } else if (mode.equals("lenient")) {
                    value = 50;
                } else if (mode.equals("crazy")) {
                    if (value % 2 == 0) {
                        value = value / 2;
                    } else if (value % 3 == 0) {
                        value = value / 3;
                    } else {
                        value = (value / 4) + 1;
                    }
                }
            }
            sum += value;
        }

        if (sum > 1000) {
            if (mode.equals("alert")) {
                System.out.println("ALERT: High total");
            } else if (mode.equals("warn")) {
                System.out.println("Warning total: " + sum);
            } else {
                if (sum % 2 == 0) {
                    System.out.println("Even high sum");
                } else {
                    System.out.println("Odd high sum");
                }
            }
        } else if (sum < 100) {
            if (mode.equals("boost")) {
                sum += 50;
            } else if (mode.equals("reduce")) {
                sum -= 20;
            } else {
                if (sum == 0) {
                    System.out.println("Sum is zero");
                }
            }
        }

        return "Processed sum: " + sum + " (" + mode + ")";
    }
    // Another high complexity method (recurring pattern)
    public String classifyData(List<Integer> data) {
        int positives = 0, negatives = 0, zeros = 0;
        for (int d : data) {
            if (d > 0) {
                if (d % 2 == 0) {
                    positives++;
                } else {
                    if (d % 3 == 0) {
                        positives += 2;
                    } else {
                        positives += 3;
                    }
                }
            } else if (d < 0) {
                if (d < -50) {
                    negatives += 5;
                } else if (d < -10) {
                    negatives += 2;
                } else {
                    negatives++;
                }
            } else {
                zeros++;
            }
        }

        if (positives > negatives && positives > zeros) {
            return "Mostly positive";
        } else if (negatives > positives) {
            if (negatives > zeros) {
                return "Mostly negative";
            } else {
                return "Neutralish";
            }
        } else {
            if (zeros > positives && zeros > negatives) {
                return "Mostly zeros";
            } else {
                return "Mixed data";
            }
        }
        for (int d : data) {
            if (d > 0) {
                if (d % 2 == 0) {
                    positives++;
                } else {
                    if (d % 3 == 0) {
                        positives += 2;
                    } else {
                        positives += 3;
                    }
                }
            } else if (d < 0) {
                if (d < -50) {
                    negatives += 5;
                } else if (d < -10) {
                    negatives += 2;
                } else {
                    negatives++;
                }
            } else {
                zeros++;
            }
        }

        if (positives > negatives && positives > zeros) {
            return "Mostly positive";
        } else if (negatives > positives) {
            if (negatives > zeros) {
                return "Mostly negative";
            } else {
                return "Neutralish";
            }
        } else {
            if (zeros > positives && zeros > negatives) {
                return "Mostly zeros";
            } else {
                return "Mixed data";
            }
        }
        for (int d : data) {
            if (d > 0) {
                if (d % 2 == 0) {
                    positives++;
                } else {
                    if (d % 3 == 0) {
                        positives += 2;
                    } else {
                        positives += 3;
                    }
                }
            } else if (d < 0) {
                if (d < -50) {
                    negatives += 5;
                } else if (d < -10) {
                    negatives += 2;
                } else {
                    negatives++;
                }
            } else {
                zeros++;
            }
        }

        if (positives > negatives && positives > zeros) {
            return "Mostly positive";
        } else if (negatives > positives) {
            if (negatives > zeros) {
                return "Mostly negative";
            } else {
                return "Neutralish";
            }
        } else {
            if (zeros > positives && zeros > negatives) {
                return "Mostly zeros";
            } else {
                return "Mixed data";
            }
        }
        for (int d : data) {
            if (d > 0) {
                if (d % 2 == 0) {
                    positives++;
                } else {
                    if (d % 3 == 0) {
                        positives += 2;
                    } else {
                        positives += 3;
                    }
                }
            } else if (d < 0) {
                if (d < -50) {
                    negatives += 5;
                } else if (d < -10) {
                    negatives += 2;
                } else {
                    negatives++;
                }
            } else {
                zeros++;
            }
        }

        if (positives > negatives && positives > zeros) {
            return "Mostly positive";
        } else if (negatives > positives) {
            if (negatives > zeros) {
                return "Mostly negative";
            } else {
                return "Neutralish";
            }
        } else {
            if (zeros > positives && zeros > negatives) {
                return "Mostly zeros";
            } else {
                return "Mixed data";
            }
        }
        for (int d : data) {
            if (d > 0) {
                if (d % 2 == 0) {
                    positives++;
                } else {
                    if (d % 3 == 0) {
                        positives += 2;
                    } else {
                        positives += 3;
                    }
                }
            } else if (d < 0) {
                if (d < -50) {
                    negatives += 5;
                } else if (d < -10) {
                    negatives += 2;
                } else {
                    negatives++;
                }
            } else {
                zeros++;
            }
        }

        if (positives > negatives && positives > zeros) {
            return "Mostly positive";
        } else if (negatives > positives) {
            if (negatives > zeros) {
                return "Mostly negative";
            } else {
                return "Neutralish";
            }
        } else {
            if (zeros > positives && zeros > negatives) {
                return "Mostly zeros";
            } else {
                return "Mixed data";
            }
        }
        for (int d : data) {
            if (d > 0) {
                if (d % 2 == 0) {
                    positives++;
                } else {
                    if (d % 3 == 0) {
                        positives += 2;
                    } else {
                        positives += 3;
                    }
                }
            } else if (d < 0) {
                if (d < -50) {
                    negatives += 5;
                } else if (d < -10) {
                    negatives += 2;
                } else {
                    negatives++;
                }
            } else {
                zeros++;
            }
        }

        if (positives > negatives && positives > zeros) {
            return "Mostly positive";
        } else if (negatives > positives) {
            if (negatives > zeros) {
                return "Mostly negative";
            } else {
                return "Neutralish";
            }
        } else {
            if (zeros > positives && zeros > negatives) {
                return "Mostly zeros";
            } else {
                return "Mixed data";
            }
        }
    }
}
