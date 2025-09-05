package edu.ccrm.service;

/**
 * Interface for transcript and GPA-related features.
 */
public interface TranscriptService {
    double computeGPA(long studentId);
    String printTranscript(long studentId);
}
