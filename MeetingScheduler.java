class MeetingScheduler {

    private List<MeetingRoom> rooms;
    private Calendar calendar;
    private NotificationService notificationService;

    public MeetingScheduler(List<MeetingRoom> rooms) {
        this.rooms = rooms;
        this.calendar = new Calendar();
        this.notificationService = new NotificationService();
    }

    public Meeting scheduleMeeting(
            List<User> users,
            TimeSlot slot,
            int requiredCapacity) {

        // 1. Check user availability
        for (User user : users) {
            if (!calendar.isUserAvailable(user, slot)) {
                throw new RuntimeException("User not available: " + user.getName());
            }
        }

        // 2. Find available room
        for (MeetingRoom room : rooms) {
            if (room.getCapacity() >= requiredCapacity && room.isAvailable(slot)) {

                // 3. Create meeting
                Meeting meeting = new Meeting(
                        UUID.randomUUID().toString(),
                        room,
                        slot,
                        users
                );

                // 4. Add to calendar
                for (User user : users) {
                    calendar.addMeeting(user, meeting);
                }

                // 5. Send notifications
                notificationService.notifyUsers(users, meeting);

                return meeting;
            }
        }

        throw new RuntimeException("No room available");
    }
}