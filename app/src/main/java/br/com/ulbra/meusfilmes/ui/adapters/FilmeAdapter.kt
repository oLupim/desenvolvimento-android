package br.com.ulbra.meusfilmes.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.meusfilmes.R
import br.com.ulbra.meusfilmes.model.Filme

class FilmeAdapter(
    private val onExcluirClick: (Filme) -> Unit
) : ListAdapter<Filme, FilmeAdapter.FilmeViewHolder>(FilmeDiffCallback()) {

    class FilmeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val textTituloFilme: TextView =
            itemView.findViewById(R.id.textTituloFilme)

        private val textDiretorFilme: TextView =
            itemView.findViewById(R.id.textDiretorFilme)

        private val textAnoFilme: TextView =
            itemView.findViewById(R.id.textAnoFilme)

        private val textSinopseFilme: TextView =
            itemView.findViewById(R.id.textSinopseFilme)

        private val buttonExcluirFilme: Button =
            itemView.findViewById(R.id.buttonExcluirFilme)

        fun bind(filme: Filme, onExcluirClick: (Filme) -> Unit) {
            textTituloFilme.text = filme.titulo
            textDiretorFilme.text = "Diretor: ${filme.diretor}"
            textAnoFilme.text = "Ano: ${filme.anoLancamento}"
            textSinopseFilme.text = filme.sinopse

            buttonExcluirFilme.setOnClickListener {
                onExcluirClick(filme)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filme, parent, false)

        return FilmeViewHolder(view)
    }

    override fun onBindViewHolder(holder: FilmeViewHolder, position: Int) {
        holder.bind(getItem(position), onExcluirClick)
    }
}

class FilmeDiffCallback : DiffUtil.ItemCallback<Filme>() {

    override fun areItemsTheSame(oldItem: Filme, newItem: Filme): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Filme, newItem: Filme): Boolean {
        return oldItem == newItem
    }
}