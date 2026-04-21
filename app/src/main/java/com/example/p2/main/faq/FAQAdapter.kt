package com.example.p2.main.faq

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseExpandableListAdapter
import android.widget.TextView
import com.example.p2.R

class FAQAdapter(private val context: Context,
                 private val questions: List<String>,
                 private val answers: List<String>
) : BaseExpandableListAdapter() {

    override fun getGroupCount(): Int {
        return questions.size
    }

    override fun getChildrenCount(groupPosition: Int): Int {
        return 1  // Setiap grup hanya memiliki satu jawaban
    }

    override fun getGroup(groupPosition: Int): Any {
        return questions[groupPosition]
    }

    override fun getChild(groupPosition: Int, childPosition: Int): Any {
        return answers[groupPosition]
    }

    override fun getGroupId(groupPosition: Int): Long {
        return groupPosition.toLong()
    }

    override fun getChildId(groupPosition: Int, childPosition: Int): Long {
        return childPosition.toLong()
    }

    override fun hasStableIds(): Boolean {
        return true
    }

    override fun getGroupView(
        groupPosition: Int,
        isExpanded: Boolean,
        convertView: View?,
        parent: ViewGroup?
    ): View {
        var groupView = convertView
        if (groupView == null) {
            val inflater =
                context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            groupView = inflater.inflate(R.layout.group_item, parent, false)
        }

        val groupTitle = groupView!!.findViewById<TextView>(R.id.group_title)
        groupTitle.text = getGroup(groupPosition) as String

        return groupView
    }

    override fun getChildView(
        groupPosition: Int,
        childPosition: Int,
        isLastChild: Boolean,
        convertView: View?,
        parent: ViewGroup?
    ): View {
        var childView = convertView
        if (childView == null) {
            val inflater =
                context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            childView = inflater.inflate(R.layout.child_item, parent, false)
        }

        val childTitle = childView!!.findViewById<TextView>(R.id.child_title)
        childTitle.text = getChild(groupPosition, childPosition) as String

        return childView
    }

    override fun isChildSelectable(groupPosition: Int, childPosition: Int): Boolean {
        return true
    }
}
