#pragma once
#include <random>
#include <vector>

using namespace std;

vector<int> rndmvec(int intervalo , int tamanho){
    int a = 0;
    int b = intervalo-1;

    random_device rd;
    mt19937 gen(rd());
    uniform_int_distribution<> dis(a,b);

    int i = 0, aux = 0;
    vector<int> V;

    for(i = 0; i < tamanho; i++){
        int n = dis(gen);
        bool  ig = false;
        for(int j = 0; j < i; j++){
            if (n == V[j]){
                ig = true;
            }
        }
        if(ig == false){
            V.push_back(n);
        }
        else{
            i--;
        }
    }

    return V;
}