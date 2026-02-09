package DMT_25K_JIOPAY_BBPS;



public class OTPManager {

    public static String getOTP() {

        String mode = ConfigReader.get("otp.mode");

        switch (mode.toLowerCase()) {

            case "db":
                return dbutils.getOTP();   // REAL OTP FROM DB

            case "config":
                return ConfigReader.get("otp.static");

            case "api":
                // Future: fetch OTP via API
                throw new RuntimeException("API OTP not implemented yet");

            default:
                throw new RuntimeException("Invalid OTP mode in config");
        }
    }
}

