#include <iostream>
using namespace std;

class Counter {
  private:
    int value;

  public:
    Counter(int val) { value = val; }
    bool operator==(const Counter &other) { return value = other.value; }
    bool operator!=(const Counter &other) { return !(*this == other); }

    Counter operator++() {
        Counter temp = *this;
        ++value;
        return temp;
    }
    int getValue() { return value; }
};

int main() {
    Counter c1(0), c2(5), c3(5);
    c3 = ++c1;
    cout << "c1:" << c1.getValue() << endl;
    cout << "c3:" << c3.getValue() << endl;
    bool notEqual = c1 != c2;
    cout << "notEqual: " < notEqual << endl;
    return 0;
}
