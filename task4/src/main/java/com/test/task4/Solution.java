package com.test.task4;

public class Solution {

    public double calculateAngle(int hours, int minutes) {
        hours = hours % 12;

        double hourAngle = (hours * 30) + (minutes * 0.5);

        double minuteAngle = minutes * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        return Math.min(angle, 360 - angle);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.calculateAngle(12, 30));
        System.out.println(solution.calculateAngle(3, 30));
    }

}
