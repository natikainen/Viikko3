package main;

import java.util.ArrayList;

public class Safe {

    private String pinCode;
    private ArrayList<String> safeFolder;

    
    public Safe(String pinCode) {
        this.pinCode = pinCode;
        this.safeFolder = new ArrayList<>();
    }

    public void changePin(String code) {
        this.pinCode = code;
    }
    
    public void addData(String data) {
        safeFolder.add(data);
    }

    public ArrayList<String> listData(String code) {
        if (pinCode.equals(code)) {
            return safeFolder;
        }
        return null;
    }
}
