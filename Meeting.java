class Meeting {
    private String meetingId;
    private MeetingRoom room;
    private TimeSlot timeSlot;
    private List<User> participants;

    public Meeting(String meetingId, MeetingRoom room, TimeSlot timeSlot, List<User> participants) {
        this.meetingId = meetingId;
        this.room = room;
        this.timeSlot = timeSlot;
        this.participants = participants;
    }
}