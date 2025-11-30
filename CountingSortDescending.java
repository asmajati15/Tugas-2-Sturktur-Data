public class CountingSortDescending {

    public static int[] countingSortDesc(int[] arr) {
        
        // 1. Cari nilai maksimum untuk ukuran array count
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // 2. Siapkan array count
        int[] count = new int[max + 1];


        // 3. Hitung frekuensi tiap angka
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // 4. Buat output array untuk hasil sorted
        int[] output = new int[arr.length];
        int index = 0;

        // 5. Loop dari nilai terbesar kebawah (DESCENDING)
        for (int i = count.length - 1; i >= 0; i--) {
            while (count[i] > 0) {
                output[index] = i;
                index++;
                count[i]--;
            }
        }

        return output;
    }

    public static void main(String[] args) {
        // Contoh data minimal 8 elemen
        int[] arr = {42, 17, 99, 63, 27, 75, 8, 50};

        System.out.println("Data sebelum sorting:");
        for (int n : arr) System.out.print(n + " ");

        // Sorting
        int[] sorted = countingSortDesc(arr);

        System.out.println("\n\nData setelah sorting (Descending):");
        for (int n : sorted) System.out.print(n + " ");
    }
}
