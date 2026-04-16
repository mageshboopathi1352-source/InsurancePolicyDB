package src.database;

import src.model.Policy;
import java.util.ArrayList;

public class PolicyDatabase {
    private ArrayList<Policy> policies = new ArrayList<>();

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public void viewPolicies() {
        for (Policy p : policies) {
            System.out.println(p);
        }
    }

    public Policy searchPolicy(int id) {
        for (Policy p : policies) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public ArrayList<Policy> getPolicies() {
        return policies;
    }
}