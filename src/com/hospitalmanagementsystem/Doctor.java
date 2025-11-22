package com.hospitalmanagementsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
    private Connection connection;
    public Doctor(Connection connection){
        this.connection=connection;
    }

    public void viewDoctors(){
        String query = "select * from doctors ";

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Doctors:");
            System.out.println("+-----------+-----------------+----------------+");
            System.out.println("| Doctor id | Name            | Specialization |");
            System.out.println("+-----------+-----------------+----------------+");

            while(resultSet.next()){
                int id =  resultSet.getInt("id");
                String name =  resultSet.getString("Name");
                String specialization = resultSet.getString("Specialization");
                System.out.printf("|  %-9s| %-16s|  %-14s|\n",id,name,specialization);
                System.out.println("+-----------+-----------------+----------------+");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorbyId(int id){
        String query = "Select * from doctors where id = ?";
        try {
            PreparedStatement preparedStatement= connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else return false;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

