package org.example;

import java.util.*;

public class RuleEngine {

    // Very high CC - multiple decision trees
    public boolean evaluateRules(Map<String, String> inputs) {
        boolean result = false;

        try {
            if (inputs.containsKey("type")) {
                String type = inputs.get("type");
                switch (type) {
                    case "A":
                        if (inputs.get("level").equals("high")) {
                            if (inputs.containsKey("flag") && inputs.get("flag").equals("true")) {
                                result = true;
                            } else {
                                if (inputs.containsKey("code")) {
                                    if (inputs.get("code").startsWith("ERR")) {
                                        result = false;
                                    } else {
                                        result = true;
                                    }
                                } else {
                                    result = false;
                                }
                            }
                        } else if (inputs.get("level").equals("low")) {
                            result = inputs.get("status").equals("active");
                        } else {
                            result = false;
                        }
                        break;
                    case "B":
                        if (inputs.getOrDefault("region", "NA").equals("EU")) {
                            if (inputs.containsKey("priority")) {
                                if (inputs.get("priority").equals("1")) {
                                    result = true;
                                } else if (inputs.get("priority").equals("2")) {
                                    result = Math.random() > 0.5;
                                } else {
                                    result = false;
                                }
                            }
                        }
                        break;
                    default:
                        result = false;
                        break;
                }
            } else {
                result = false;
            }
        } catch (Exception e) {
            System.out.println("Rule exception: " + e.getMessage());
            result = false;
        }

        // another nested set of logic
        if (result) {
            if (inputs.containsKey("confirm") && inputs.get("confirm").equals("yes")) {
                result = true;
            } else {
                if (inputs.containsKey("timeout")) {
                    int t = Integer.parseInt(inputs.get("timeout"));
                    if (t > 1000) {
                        result = false;
                    }
                }
            }
        }

        return result;
    }
}
