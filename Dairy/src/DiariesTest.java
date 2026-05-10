public class DiariesTest {

      private Diaries diaries;

      public void allTestCases() {

            diaries = new Diaries();

            System.out.println("Running tests...\n");

            diaries.add("Bimpe", "1234");

            if (diaries.findByUsername("Bimpe") != null) {
                  System.out.println("Add diary test passed");
            } else {
                  System.out.println("Add diary test failed");
            }

            Diary foundDiary = diaries.findByUsername("Bimpe");

            if (foundDiary != null) {
                  System.out.println("Find diary test passed");
            } else {
                  System.out.println("Find diary test failed");
            }

            foundDiary.unlockDiary("1234");

            if (!foundDiary.isLocked()) {
                  System.out.println("Unlock diary test passed");
            } else {
                  System.out.println("Unlock diary test failed");
            }

            foundDiary.lockDiary();

            if (foundDiary.isLocked()) {
                  System.out.println("Lock diary test passed");
            } else {
                  System.out.println("Lock diary test failed");
            }

            foundDiary.unlockDiary("1234");


            foundDiary.createEntry("My Day", "Today was good");

            if (foundDiary.findEntryById(1) != null) {
                  System.out.println("Create entry test passed");
            } else {
                  System.out.println("Create entry test failed");
            }


            foundDiary.updateEntry(1, "Updated Title", "Updated Body");

            Entry updatedEntry = foundDiary.findEntryById(1);

            if (updatedEntry.getTitle().equals("Updated Title")) {
                  System.out.println("Update entry test passed");
            } else {
                  System.out.println("Update entry test failed");
            }

            foundDiary.deleteEntry(1);

            if (foundDiary.findEntryById(1) == null) {
                  System.out.println("Delete entry test passed");
            } else {
                  System.out.println("Delete entry test failed");
            }

            diaries.delete("Bimpe", "1234");

            if (diaries.findByUsername("Bimpe") == null) {
                  System.out.println("Delete diary test passed");
            } else {
                  System.out.println("Delete diary test failed");
            }

            System.out.println("\nAll tests completed.");
      }

      public static void main(String[] args) {

            DiariesTest test = new DiariesTest();

            test.allTestCases();
      }
}