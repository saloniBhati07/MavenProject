package com.company.ems.main;

import com.company.ems.util.DBConnectionUtil;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection connection = DBConnectionUtil.getConnection();

        if (connection != null) {
            System.out.println("Connection Successful!");
        } else {
            System.out.println("Connection Failed!");
        }
    }
}