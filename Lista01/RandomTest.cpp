#include<iostream>
#include<random>
#include<vector>
#include "RandomVec.hpp"

using namespace std;

int main(){
    int a = 1;
    int b = 100;

    random_device rd;
    mt19937 gen(rd());
    uniform_int_distribution<> dis(a,b);


    vector<int> V = rndmvec(100, 10);

    for(int i=0; i<V.size(); ++i)
       cout << V[i] << endl; 
    return 0;

}