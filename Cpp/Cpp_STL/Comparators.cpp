#include <bits/stdc++.h>
#include <iostream>

using namespace std;

/*--------------------------------------------------
  Comparator for pair<int,int>
  Rule:
  1. First element -> ascending
  2. If first same -> second element descending
---------------------------------------------------*/
bool pairComparator(const pair<int, int>& a, const pair<int, int>& b) {
    if (a.first != b.first)
        return a.first < b.first;   // ascending
    return a.second > b.second;     // descending
}

/*--------------------------------------------------
  Comparator for int
  Rule:
  Sort in descending order
---------------------------------------------------*/
bool myComparator(int a, int b) {
    return a > b;   // descending order
}

/*--------------------------------------------------
  Print functions
---------------------------------------------------*/
void printVector(const vector<int>& v) {
    for (int x : v)
        cout << x << " ";
    cout << endl;
}

void printPairs(const vector<pair<int, int>>& v) {
    for (auto p : v)
        cout << p.first << " " << p.second << endl;
    cout << endl;
}

/*--------------------------------------------------
  Main Function
---------------------------------------------------*/
int main() {

    // ===== PART 1: SORTING VECTOR OF PAIRS =====
    int n;
    cout << "Enter number of pairs: ";
    cin >> n;

    vector<pair<int, int>> pairs(n);
    cout << "Enter pairs (first second):\n";
    for (int i = 0; i < n; i++) {
        cin >> pairs[i].first >> pairs[i].second;
    }

    sort(pairs.begin(), pairs.end(), pairComparator);

    cout << "\nSorted pairs:\n";
    printPairs(pairs);

    // ===== PART 2: SORTING VECTOR OF INTS =====
    vector<int> vec = {1, 3, 5, 6, 2};

    // Default sort (ascending)
    // sort(vec.begin(), vec.end());

    // Custom sort (descending)
    sort(begin(vec), end(vec), myComparator);

    cout << "Sorted integers (descending):\n";
    printVector(vec);

    return 0;
}
