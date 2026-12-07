#include <iostream>
using namespace std;
 int count = 500; //global variable

 class counter {
    public:
       void display();
 };

 void counter::display() {//defined outside class 
    int count =20; //local variable 
    cout << "local count = " << count << endl;
    cout << "global count = " << ::count << endl; // uses :: to reach global 

 }
      int main() {
        counter c;
        c.display();
        return 0;
 }