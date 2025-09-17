package com.example.local_db.Adpater

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.local_db.Entity.Feedback
import com.example.local_db.R

class FeedbackAdapter(
    private var feedbackList: MutableList<Feedback>,
    private val context: Context,
    private val currentUserEmail: String,
    private val isAdmin: Boolean,
    private val onUpdate: (Feedback) -> Unit,
    private val onDelete: (Feedback) -> Unit
) : RecyclerView.Adapter<FeedbackAdapter.FeedbackViewHolder>() {

    inner class FeedbackViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvId: TextView = itemView.findViewById(R.id.tvId)
        val tvFeedback: TextView = itemView.findViewById(R.id.tvFeedback)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val btnView: Button = itemView.findViewById(R.id.btnView)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeedbackViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_feedback, parent, false)
        return FeedbackViewHolder(view)
    }

    override fun onBindViewHolder(holder: FeedbackViewHolder, position: Int) {
        val feedback = feedbackList[position]

        holder.tvId.text = feedback.id.toString()
        holder.tvFeedback.text = feedback.content
        holder.tvDate.text = android.text.format.DateFormat.format("yyyy-MM-dd", feedback.timestamp)

        holder.btnView.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Feedback")
                .setMessage(feedback.content)
                .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                .show()
        }

        if (isAdmin || feedback.userEmail == currentUserEmail) {
            holder.btnEdit.visibility = View.VISIBLE
            holder.btnDelete.visibility = View.VISIBLE

            holder.btnEdit.setOnClickListener { showEditDialog(feedback, position) }
            holder.btnDelete.setOnClickListener {
                AlertDialog.Builder(context)
                    .setTitle("Delete Feedback")
                    .setMessage("Are you sure you want to delete this feedback?")
                    .setPositiveButton("Yes") { dialog, _ ->
                        onDelete(feedback)
                        feedbackList.removeAt(position)
                        notifyItemRemoved(position)
                        notifyItemRangeChanged(position, feedbackList.size)
                        dialog.dismiss()
                    }
                    .setNegativeButton("No") { dialog, _ -> dialog.dismiss() }
                    .show()
            }
        } else {
            holder.btnEdit.visibility = View.GONE
            holder.btnDelete.visibility = View.GONE
        }
    }

    private fun showEditDialog(feedback: Feedback, position: Int) {
        val dialogView = LayoutInflater.from(context)
            .inflate(R.layout.dialog_edit_feedback, null)
        val etFeedback = dialogView.findViewById<TextView>(R.id.etFeedbackContent)
        etFeedback.text = feedback.content

        val dialog = AlertDialog.Builder(context)
            .setView(dialogView)
            .create()

        val btnUpdate = dialogView.findViewById<Button>(R.id.btnUpdate)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        btnUpdate.setOnClickListener {
            val updatedContent = etFeedback.text.toString().trim()
            if (updatedContent.isNotEmpty()) {
                val updatedFeedback = feedback.copy(content = updatedContent)
                feedbackList[position] = updatedFeedback
                notifyItemChanged(position)
                onUpdate(updatedFeedback)
                dialog.dismiss()
            } else {
                Toast.makeText(context, "Feedback cannot be empty", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    override fun getItemCount(): Int = feedbackList.size

    fun setData(newList: List<Feedback>) {
        feedbackList.clear()
        feedbackList.addAll(newList)
        notifyDataSetChanged()
    }
}
