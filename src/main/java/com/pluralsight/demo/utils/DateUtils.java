package com.pluralsight.demo.utils;

import java.time.LocalDate;

public class DateUtils {

    public static String currentDate(){
        LocalDate currentDate = LocalDate.now();
        return currentDate.toString();
    }
}
