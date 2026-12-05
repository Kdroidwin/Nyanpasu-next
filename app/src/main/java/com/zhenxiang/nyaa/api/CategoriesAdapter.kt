package com.zhenxiang.nyaa.api

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.zhenxiang.nyaa.AppUtils
import com.zhenxiang.nyaa.R

class CategoriesAdapter(context: Context, objects: Array<ReleaseCategory>) :
    ArrayAdapter<ReleaseCategory>(
        context,
        R.layout.category_spinner_item,
        R.id.category_name,
        listOf(*objects)
    ) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = super.getView(position, convertView, parent)
        bindCategory(view, getItem(position))
        return view
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = super.getDropDownView(position, convertView, parent)
        bindCategory(view, getItem(position))
        return view
    }

    private fun bindCategory(view: View, category: ReleaseCategory?) {
        category ?: return
        view.findViewById<TextView>(R.id.category_name).text =
            AppUtils.getReleaseCategoryString(view.context, category)

        CategoryIconBinder.bind(view.findViewById(R.id.category_icon), category)
    }
}
