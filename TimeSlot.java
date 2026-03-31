class TimeSlot {
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public boolean overlaps(TimeSlot other) {
        return !(this.endTime.isBefore(other.startTime) || 
                 this.startTime.isAfter(other.endTime));
    }
}