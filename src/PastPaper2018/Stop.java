/*
Contributor
 */
package PastPaper2018;

/**
 *
 * @author Contributor
 */
public class Stop {

    private String stopname;
    private String routecodes;
    private int stoptype;

    public static final int STOPTYPE_CAFE = 1;
    public static final int STOPTYPE_SHELTER = 2;
    public static final int STOPTYPE_EXPRESS = 3;
    public static final int STOPTYPE_OTHER = 4;

    public Stop(String instopname, String inroutecodes, int instoptype) {
        stopname = instopname;
        routecodes = inroutecodes;
        switch (stoptype) {
            case 1:
                stoptype = STOPTYPE_CAFE;
                break;
            case 2:
                stoptype = STOPTYPE_SHELTER;
                break;
            case 3:
                stoptype = STOPTYPE_EXPRESS;
                break;
            case 4:
                stoptype = STOPTYPE_OTHER;
                break;
            default:
                stoptype = STOPTYPE_OTHER;

        }
        stoptype = instoptype;

    }

    public String getStopTypename() {
        switch (stoptype) {
            case 1:
                stoptype = STOPTYPE_CAFE;
                return "Cafe";
            case 2:
                stoptype = STOPTYPE_SHELTER;
                return "Shelter";
            case 3:
                stoptype = STOPTYPE_EXPRESS;
                return "express";
            case 4:
                stoptype = STOPTYPE_OTHER;
                return "Other";
            default:
                stoptype = STOPTYPE_OTHER;
                return "Other";

        }

    }

    @Override
    public String toString() {
        return "Stop{" + "stopname=" + stopname + "\t, stop type name=" + getStopTypename() + '}';
    }

    public boolean ispartofroute(char r) {
        if (routecodes.contains("" + r)) {
            return true;
        } else {
            return false;
        }
    }

    
}
