package com.example.asha_lab.ui.theme;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import java.util.ArrayList;
import java.util.List;

public class ViewpagerAdapter extends FragmentPagerAdapter {
    private List<String> fragmentTitleList=new ArrayList<>();
    private List<Fragment> fragmentList=new ArrayList<>();//list of class
    public ViewpagerAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }
    public void addFragment(Fragment fragment,String title){
        fragmentTitleList.add(title);
        fragmentList.add(fragment);
    }


    @Nullable
    @Override
    public CharSequence getPageTitle(int position){
        return fragmentTitleList.get(position);
    }
    @NonNull
    @Override
    public Fragment getItem(int position) {

        return fragmentList.get(position);//object return
    }
    @Override
    public int getCount(){
        return fragmentList.size();// auto looping only need to initialize
    }


}
