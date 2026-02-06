package com.meet.backend.db;

import java.sql.Connection;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection conn = Db.getConnection()) {
            System.out.println("Connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
