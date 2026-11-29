package com.example.dc_office38.KhondokerAbdullah_2411686;

import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceGuideline;

import java.time.LocalDate;
import java.util.ArrayList;

public class DummyDataGenerator {

    public static void main(String[] args) {
        generateAllDummyData();
        System.out.println("All binary files (.bin) generated successfully!");
    }

    public static void generateAllDummyData() {
        // 1. Citizens
        ArrayList<Citizen> citizens = new ArrayList<>();
        citizens.add(new Citizen(2411686, "Khondaker Abdullah", "1234", "1999123456789", "01711000001", "Dhanmondi, Dhaka"));
        citizens.add(new Citizen(1001, "Rahim Uddin", "1234", "1988987654321", "01811000002", "Mirpur, Dhaka"));
        citizens.add(new Citizen(1002, "Fatema Begum", "1234", "1992456789123", "01911000003", "Uttara, Dhaka"));
        Utility.overwriteAllObjects("CitizenData.bin", citizens);

        // 2. Assistant Commissioner (Land)
        ArrayList<AssistantCommissionerLand> acList = new ArrayList<>();
        acList.add(new AssistantCommissionerLand(5001, "Tanvir Ahmed (AC Land)", "1234", "Dhanmondi Revenue Circle"));
        acList.add(new AssistantCommissionerLand(5002, "Nusrat Jahan (AC Land)", "1234", "Mirpur Revenue Circle"));
        Utility.overwriteAllObjects("ACLandData.bin", acList);

        // 3. Service Guidelines (Citizen Goal-3)
        ArrayList<ServiceGuideline> guidelines = new ArrayList<>();
        guidelines.add(new ServiceGuideline("SRV-01", "Land Mutation (Namjari)", "Land Service",
                "Valid recorded owner or legal heir with registered deed.",
                "NID Copy, Registered Deed, Latest Khatian (CS/SA/RS), DCR Receipt",
                1150.0, "28 Working Days",
                "Fill out mutation form accurately, attach scanned deed & khatian, and pay mutation fee online."));
        guidelines.add(new ServiceGuideline("SRV-02", "Certified Khatian / Porcha Copy", "Record Room Service",
                "Any citizen possessing valid Mouza, JL No, and Khatian number.",
                "NID Copy, Previous Khatian Reference, Court Fee Stamp",
                100.0, "7 Working Days",
                "Select survey type (CS/SA/RS/BS), enter Khatian number, and pay copying fee."));
        guidelines.add(new ServiceGuideline("SRV-03", "Land Development Tax (Khajna)", "Revenue Service",
                "Registered landholder under respective Union Land Office.",
                "NID Copy, Khatian No, Previous Tax Receipt (Dakhila)",
                500.0, "3 Working Days",
                "Verify holding details and pay annual land development tax to receive digital Dakhila."));
        guidelines.add(new ServiceGuideline("SRV-04", "General Certificate / NOC", "Administrative Service",
                "Permanent resident of the district.",
                "NID Copy, Ward Councilor Certificate, Passport Size Photo",
                200.0, "10 Working Days",
                "Submit personal details and purpose of NOC along with supporting certificates."));
        Utility.overwriteAllObjects("ServiceGuidelineData.bin", guidelines);

        // 4. Service Applications (Citizen Goal-1, 2, 4, 5, 6 & AC Land Goal-5, 6, 7, 8)
        ArrayList<ServiceApplication> applications = new ArrayList<>();
        applications.add(new ServiceApplication("APP-101", 2411686, "1999123456789", "Khondaker Abdullah",
                "01711000001", "Land Mutation (Namjari)", "Mouza: Dhanmondi, Plot: 45, Khatian: 112",
                "NID.pdf, Sale_Deed.pdf", LocalDate.now().minusDays(5), "Pending", 1150.0, "Unpaid", "Awaiting verification"));
        applications.add(new ServiceApplication("APP-102", 2411686, "1999123456789", "Khondaker Abdullah",
                "01711000001", "Certified Khatian / Porcha Copy", "RS Khatian No: 890, Mouza: Lalbagh",
                "NID.pdf", LocalDate.now().minusDays(2), "Submitted", 100.0, "Paid", "Newly submitted"));
        applications.add(new ServiceApplication("APP-103", 1001, "1988987654321", "Rahim Uddin",
                "01811000002", "Land Development Tax (Khajna)", "Holding No: 22/A, Mirpur Circle",
                "NID.pdf, Old_Dakhila.pdf", LocalDate.now().minusDays(10), "Verified", 500.0, "Paid", "Documents verified by AC Land"));
        Utility.overwriteAllObjects("ServiceApplicationData.bin", applications);

        // 5. Sample Receipt
        ArrayList<FeePaymentReceipt> receipts = new ArrayList<>();
        receipts.add(new FeePaymentReceipt("TXN-9001", "APP-102", 2411686, "bKash", 100.0, LocalDate.now().minusDays(2), "Paid"));
        Utility.overwriteAllObjects("FeePaymentReceiptData.bin", receipts);

        // 6. Sample Appointment
        ArrayList<AppointmentBooking> appointments = new ArrayList<>();
        appointments.add(new AppointmentBooking("APT-301", 2411686, "Land Mutation Hearing",
                "AC (Land) Office, Dhanmondi Circle", LocalDate.now().plusDays(3), "10:00 AM - 10:30 AM",
                "01711000001", "Confirmed"));
        Utility.overwriteAllObjects("AppointmentBookingData.bin", appointments);

        // 7. Sample Complaint
        ArrayList<CitizenComplaint> complaints = new ArrayList<>();
        complaints.add(new CitizenComplaint("CMP-701", 2411686, "APP-101", "Delay in Processing",
                "Mutation file pending", "Submitted all deeds 5 days ago, requesting update.",
                "Receipt_Scan.pdf", LocalDate.now().minusDays(1), "Open"));
        Utility.overwriteAllObjects("CitizenComplaintData.bin", complaints);
    }
}
