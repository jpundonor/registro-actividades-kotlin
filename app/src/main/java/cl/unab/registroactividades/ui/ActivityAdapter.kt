package cl.unab.registroactividades.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import cl.unab.registroactividades.data.model.Activity
import cl.unab.registroactividades.databinding.ItemActivityBinding

class ActivityAdapter(private var activities: List<Activity>) : RecyclerView.Adapter<ActivityAdapter.ActivityViewHolder>() {

    class ActivityViewHolder(private val binding: ItemActivityBinding) : RecyclerView.ViewHolder(binding.root){

        fun bind(activity: Activity){
            binding.txtName.text = activity.name
            binding.txtDateTime.text = "${activity.date} - ${activity.time}"
            binding.txtDescription.text = activity.description
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivityViewHolder {
        val binding = ItemActivityBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ActivityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ActivityAdapter.ActivityViewHolder, position: Int) {
        holder.bind(activities[position])
    }

    override fun getItemCount(): Int = activities.size


    fun updateList(newList: List<Activity>){
        activities = newList
        notifyDataSetChanged()
    }
}