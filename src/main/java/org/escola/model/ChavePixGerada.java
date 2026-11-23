package org.escola.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.UniqueConstraint;
import javax.xml.bind.annotation.XmlRootElement;

// Um codigo Pix estatico ("copia e cola") gerado pela secretaria pra cobrar um
// valor avulso dos pais (ex: "Dia das Maes", "Festa Junina") -- sem vinculo com
// aluno/turma, so pra copiar e mandar por WhatsApp/email.
@SuppressWarnings("serial")
@Entity
@XmlRootElement
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "id"))
public class ChavePixGerada implements Serializable {

	@Id
	@GeneratedValue
	private Long id;

	@Column
	private double valor;

	@Column
	private String descricao;

	@Temporal(TemporalType.DATE)
	@Column
	private Date dataVencimento;

	@Column(length = 400)
	private String payload;

	@Temporal(TemporalType.TIMESTAMP)
	@Column
	private Date dataCriacao;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

}
