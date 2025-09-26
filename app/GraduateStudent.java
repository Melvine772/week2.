package com.yourdomain.yourappname;

import android.os.Parcel;

public class GraduateStudent extends Student {
    private String researchTopic;

    // Constructor
    public GraduateStudent(String name, String studentId, String researchTopic) {
        super(name, studentId);
        this.researchTopic = researchTopic;
    }

    public String getResearchTopic() { return researchTopic; }
    public void setResearchTopic(String researchTopic) { this.researchTopic = researchTopic; }

    // Parcelable implementation
    protected GraduateStudent(Parcel in) {
        super(in);  // Call Student(Parcel) to read name & studentId
        researchTopic = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags); // Write parent fields
        dest.writeString(researchTopic);
    }

    public static final Creator<GraduateStudent> CREATOR = new Creator<GraduateStudent>() {
        @Override
        public GraduateStudent createFromParcel(Parcel in) {
            return new GraduateStudent(in);
        }

        @Override
        public GraduateStudent[] newArray(int size) {
            return new GraduateStudent[size];
        }
    };
}
