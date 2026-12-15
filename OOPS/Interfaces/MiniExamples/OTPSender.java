package OOPS.Interfaces.MiniExamples;

public class OTPSender {

    public static void main(String[] args) {
        LoginService data = new LoginService(new SMSOtpSender());
        data.requestLogin("9888122112");
        LoginService data2 = new LoginService(new EmailOtpSender());
        data2.requestLogin("google@com");//test case credentials
        LoginService data3 = new LoginService(new WhatsAppOTPSender());
        data3.requestLogin("andrew");
    }
}

interface Otp {

    void sendOtp(String to, String OTP);

    default void sendMessage() {
        System.out.println("OTP Message have been recieved");
    }

    default void SMSOTP() {
        System.out.println("SMS OTP");
    }

    default void EmailOTP() {
        System.out.println("Email OTP");
    }

    default void WhatsAppOTP() {
        System.out.println("WhatsApp OTP");
    }
}

class SMSOtpSender implements Otp {

    @Override
    public void sendOtp(String to, String OTP) {
        sendMessage();
        SMSOTP();
        System.out.println("SMS to " + to + " Your OTP is: " + OTP);

    }

}

class EmailOtpSender implements Otp {

    @Override
    public void sendOtp(String to, String OTP) {

        sendMessage();
        EmailOTP();
        System.out.println("Email to " + to + " Your OTP is: " + OTP);
    }
}

class WhatsAppOTPSender implements Otp {

    @Override
    public void sendOtp(String to, String OTP) {

        sendMessage();
        WhatsAppOTP();
        System.out.println("WhatsApp OTP to: " + to + " Your OTP is: " + OTP);
    }

}

class LoginService {

    private final Otp otp;

    public LoginService(Otp otp) {
        this.otp = otp;
    }

    public void requestLogin(String contact) {
        otp.sendOtp(contact, "4012"); //hardcoded otp here
    }
}
