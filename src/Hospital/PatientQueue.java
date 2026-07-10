/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hospital;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {

    private static Queue<Integer> patientQueue = new LinkedList<>();

    // Add patient token
    public static void addPatient(int tokenNo) {
        patientQueue.offer(tokenNo);
    }

    // Call next patient
    public static Integer callNextPatient() {

        if(patientQueue.isEmpty()) {
            return null;
        }

        return patientQueue.poll();
    }

    // Check next patient without removing
    public static Integer peekNextPatient() {

        if(patientQueue.isEmpty()) {
            return null;
        }

        return patientQueue.peek();
    }

    // Queue size
    public static int getQueueSize() {
        return patientQueue.size();
    }

    // Check if empty
    public static boolean isEmpty() {
        return patientQueue.isEmpty();
    }
}