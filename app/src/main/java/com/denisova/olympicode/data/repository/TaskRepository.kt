package com.denisova.olympicode.data.repository

import com.denisova.olympicode.data.model.Task
import com.denisova.olympicode.data.model.TestCase

class TaskRepository {

    fun getTasksByDifficulty(difficulty: String): List<Task> {
        return when (difficulty) {
            "Easy" -> listOf(easyTask)
            "Medium" -> listOf(mediumTask)
            "Hard" -> listOf(hardTask)
            "Olympiad" -> listOf(olympiadTask)
            else -> emptyList()
        }
    }

    // Примеры задач (можно расширить до 25)
    private val easyTask = Task(
        id = 1,
        title = "Сумма двух чисел",
        description = "Даны два целых числа a и b. Выведите их сумму.",
        difficulty = "Easy",
        sampleInput = "3 5",
        sampleOutput = "8",
        testCases = listOf(
            TestCase("10 -3", "7"),
            TestCase("0 0", "0"),
            TestCase("-100 -200", "-300")
        ),
        solutionCode = """
            #include <iostream>
            using namespace std;
            int main() {
                int a, b;
                cin >> a >> b;
                cout << a + b << endl;
                return 0;
            }
        """.trimIndent()
    )

    private val mediumTask = Task(
        id = 2,
        title = "Минимальный элемент",
        description = "Найдите минимальный элемент в массиве.",
        difficulty = "Medium",
        sampleInput = "5\n3 -1 4 1 -5",
        sampleOutput = "-5",
        testCases = listOf(
            TestCase("3\n10 20 5", "5"),
            TestCase("1\n-999999999", "-999999999"),
            TestCase("4\n0 0 0 0", "0")
        ),
        solutionCode = """
            #include <iostream>
            #include <vector>
            #include <climits>
            using namespace std;
            int main() {
                int n;
                cin >> n;
                vector<int> arr(n);
                for (int i = 0; i < n; ++i) cin >> arr[i];
                int min_val = INT_MAX;
                for (int x : arr) if (x < min_val) min_val = x;
                cout << min_val << endl;
                return 0;
            }
        """.trimIndent()
    )

    private val hardTask = Task(
        id = 3,
        title = "Бинарный поиск",
        description = "Проверьте, содержится ли число x в отсортированном массиве.",
        difficulty = "Hard",
        sampleInput = "5\n1 3 5 7 9\n5",
        sampleOutput = "YES",
        testCases = listOf(
            TestCase("3\n1 2 3\n4", "NO"),
            TestCase("1\n100\n100", "YES"),
            TestCase("5\n-10 -5 0 5 10\n-5", "YES")
        ),
        solutionCode = """
            #include <iostream>
            #include <vector>
            #include <algorithm>
            using namespace std;
            int main() {
                int n; cin >> n;
                vector<int> arr(n);
                for (int i = 0; i < n; ++i) cin >> arr[i];
                int x; cin >> x;
                bool found = binary_search(arr.begin(), arr.end(), x);
                cout << (found ? "YES" : "NO") << endl;
                return 0;
            }
        """.trimIndent()
    )

    private val olympiadTask = Task(
        id = 4,
        title = "Количество инверсий",
        description = "Найдите количество инверсий в массиве.",
        difficulty = "Olympiad",
        sampleInput = "4\n3 1 2 4",
        sampleOutput = "2",
        testCases = listOf(
            TestCase("3\n3 2 1", "3"),
            TestCase("1\n5", "0"),
            TestCase("5\n1 2 3 4 5", "0")
        ),
        solutionCode = """
            #include <iostream>
            #include <vector>
            using namespace std;
            long long merge_count(vector<long long>& arr, int l, int m, int r) {
                vector<long long> left(arr.begin() + l, arr.begin() + m + 1);
                vector<long long> right(arr.begin() + m + 1, arr.begin() + r + 1);
                int i = 0, j = 0, k = l;
                long long inv_count = 0;
                while (i < left.size() && j < right.size()) {
                    if (left[i] <= right[j]) arr[k++] = left[i++];
                    else { arr[k++] = right[j++]; inv_count += (left.size() - i); }
                }
                while (i < left.size()) arr[k++] = left[i++];
                while (j < right.size()) arr[k++] = right[j++];
                return inv_count;
            }
            long long merge_sort_count(vector<long long>& arr, int l, int r) {
                long long inv_count = 0;
                if (l < r) {
                    int m = l + (r - l) / 2;
                    inv_count += merge_sort_count(arr, l, m);
                    inv_count += merge_sort_count(arr, m + 1, r);
                    inv_count += merge_count(arr, l, m, r);
                }
                return inv_count;
            }
            int main() {
                int n; cin >> n;
                vector<long long> arr(n);
                for (int i = 0; i < n; ++i) cin >> arr[i];
                cout << merge_sort_count(arr, 0, n - 1) << endl;
                return 0;
            }
        """.trimIndent()
    )
}