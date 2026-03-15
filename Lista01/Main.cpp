#include<iostream>
#include<vector>
#include<chrono>
#include<numeric>
#include "BubbleSort.hpp"
#include "QuickSort.hpp"
#include "MergeSort.hpp"
#include "RandomVec.hpp"

using namespace std;
using namespace chrono;

int main(){
    vector<int> dez = rndmvec(100000,10);

    vector<int> cem = rndmvec(100000,100);

    vector<int> mil = rndmvec(100000,1000);

    vector<int> dmil = rndmvec(100000, 10000);

    auto iniciosrtdez = steady_clock::now();

    MergeSort(dmil,0,dmil.size());

    auto fimsrtdez = steady_clock::now();

    auto temposort = duration_cast<microseconds>(fimsrtdez - iniciosrtdez);

    cout<< temposort.count() << "mcs"<<endl;

}