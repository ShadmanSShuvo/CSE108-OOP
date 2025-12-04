#include <iostream>
using namespace std;

class A {
  public:
    virtual void f1() { cout << "A::f1" <<" "; }
    virtual void f2() { cout << "A::f2" <<" "; }
};

class B : public A {
  public:
    void f1() { cout << "B::f1" <<" "; }

    virtual void f3() { cout << "B::f3" << ""; }
};

class C: public B{
    public:
        void f2(int x){
            cout << "C::f3" << " ";
        }
};

int main(int argc, char const *argv[])
{
    A* obj = new C();
    obj->f1();
    obj->f2();
    delete obj;
    return 0;
}
