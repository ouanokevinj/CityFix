public enum ReportStatus{
    SUBMITTED,
    UNDER_REVIEW,
    IN_PROGRESS,
    RESOLVED;

    public ReportStatus next() {
        if (this == SUBMITTED) {
            return UNDER_REVIEW;
        }
        
        if (this == UNDER_REVIEW) {
            return IN_PROGRESS;
        }

        if (this == IN_PROGRESS) {
            return RESOLVED;
        }

        return null;
    }
}