package src.util;

import src.model.Policy;
import src.model.PolicyType;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE = "data/policies.csv";

    public static void save(ArrayList<Policy> list) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));
        for (Policy p : list) {
            bw.write(p.getId() + "," + p.getHolderName() + "," + p.getType() + "," + p.getPremium());
            bw.newLine();
        }
        bw.close();
    }

    public static ArrayList<Policy> load() throws Exception {
        ArrayList<Policy> list = new ArrayList<>();
        File file = new File(FILE);
        if (!file.exists()) return list;

        BufferedReader br = new BufferedReader(new FileReader(FILE));
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            list.add(new Policy(
                Integer.parseInt(data[0]),
                data[1],
                PolicyType.valueOf(data[2]),
                Double.parseDouble(data[3])
            ));
        }
        br.close();
        return list;
    }
}