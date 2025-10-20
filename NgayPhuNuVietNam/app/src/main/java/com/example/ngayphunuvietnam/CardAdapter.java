package com.example.ngayphunuvietnam;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class CardAdapter extends BaseAdapter {

    private Context context;
    private int[] cards;

    public CardAdapter(Context context, int[] cards){
        this.context = context;
        this.cards = cards;
    }

    @Override
    public int getCount() {
        return cards.length;
    }

    @Override
    public Object getItem(int i) {
        return cards[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ImageView img = new ImageView(context);
        img.setImageResource(cards[i]);
        img.setLayoutParams(new ViewGroup.LayoutParams(400, 400));
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return img;
    }
}
