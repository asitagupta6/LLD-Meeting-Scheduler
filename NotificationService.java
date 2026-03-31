class NotificationService {
    public void notifyUsers(List<User> users, Meeting meeting) {
        for (User user : users) {
            System.out.println("Notification sent to " + user.getEmail());
        }
    }
}