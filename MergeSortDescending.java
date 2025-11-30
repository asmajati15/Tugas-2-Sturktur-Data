public class MergeSortDescending {

    // Fungsi untuk menggabungkan dua sub-array (merge)
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Membuat array sementara
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Memindahkan data ke array sementara
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;

        // Merge array L dan R ke arr, tapi DESCENDING (besar → kecil)
        while (i < n1 && j < n2) {
            if (L[i] >= R[j]) {   // perbedaan utama dari ascending
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // Copy sisa elemen di L jika ada
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // Copy sisa elemen di R jika ada
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Fungsi Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            // Rekursi membagi array menjadi dua bagian
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Gabungkan kembali
            merge(arr, left, mid, right);
        }
    }

    public static void main(String[] args) {

        // 8 elemen bisa kamu tentukan sendiri
        int[] arr = { 42, 17, 8, 99, 63, 27, 75, 50 };

        System.out.println("Data sebelum diurutkan:");
        for (int n : arr) System.out.print(n + " ");

        mergeSort(arr, 0, arr.length - 1);

        System.out.println("\n\nData setelah diurutkan (DESCENDING):");
        for (int n : arr) System.out.print(n + " ");
    }
}
