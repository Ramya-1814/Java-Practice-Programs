class Configuration{
    static String appName;
    static String version;
    static int maxSessions;

    static{
        appName = "Qtube";
        version = "2.0L";
        maxSessions = 100;
    }

    static void display(){
        System.out.println("Application Name:" + appName);
        System.out.println("Application version:" + version);
        System.out.println("Maximum Session handled by the Application:" + maxSessions);
    }

    static boolean isVersionSupported(String givenVersion){
        if(version.equals(givenVersion)){
            return true;
        }
        else{
            return false;
        }
    }
}

public class ApplicationConfiguration{
    public static void main(String[] args){
        Configuration.display();

        String checkVersion = "2.0";
        if(Configuration.isVersionSupported(checkVersion)){
            System.out.println("Version " + checkVersion + " is supported");
        }
        else{
            System.out.println("Version " + checkVersion + " is not supported");
        }
    }
}