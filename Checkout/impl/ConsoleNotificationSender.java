class ConsoleNotificationSender implements NotificationSender{
  public void send(String to, String Message){
    System.out.println("Notify " + to + Message);
  }
}
