class Calendar {
    private Map<String, List<Meeting>> userMeetings; // userId -> meetings

    public void addMeeting(User user, Meeting meeting) {
        userMeetings.putIfAbsent(user.getUserId(), new ArrayList<>());
        userMeetings.get(user.getUserId()).add(meeting);
    }

    public boolean isUserAvailable(User user, TimeSlot slot) {
        List<Meeting> meetings = userMeetings.getOrDefault(user.getUserId(), new ArrayList<>());
        for (Meeting m : meetings) {
            if (m.getTimeSlot().overlaps(slot)) return false;
        }
        return true;
    }
}