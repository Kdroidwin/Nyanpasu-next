package com.zhenxiang.nyaa.api

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.LayoutRes
import com.zhenxiang.nyaa.AppUtils
import com.zhenxiang.nyaa.R

class CategoriesAdapter: ArrayAdapter<ReleaseCategory> {

    constructor(context: Context, @LayoutRes resource: Int, objects: Array<ReleaseCategory>):
            super(context, R.layout.category_spinner_item, 0, listOf(*objects)) {
            }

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

    override fun getFilter(): Filter {
        return super.getFilter()
    }
}
