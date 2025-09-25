package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import java.time.LocalDateTime;

@MappedSuperclass
public abstract class Log implements IEntity<Long> {
//	@Id
//	@GeneratedValue(generator = "log-seq-gen")
//	@org.hibernate.annotations.GenericGenerator(name = "log-seq-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
//			parameters = {
//					@org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
//					@org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
//					@org.hibernate.annotations.Parameter(name = "sequence_name", value = "log_seq")
//			})
//	private Long id;


	@Id
	@GeneratedValue(generator="SLOG_SEQ-gen")
	@org.hibernate.annotations.GenericGenerator(name = "SLOG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
			parameters = {
					@org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
					@org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
					@org.hibernate.annotations.Parameter(name = "sequence_name", value = "SLOG_SEQ")
			})
	private Long id;

	@Column(name = "log_level")
	private LogLevel logLevel;

//	@Embedded
//	@AttributeOverrides({
//			@AttributeOverride(name = "dayDate.date", column = @Column(name = "log_date")),
//			@AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "log_time"))
//	})
//	private DateTime logTime;

	@Column(name = "LOG_DATETIME", columnDefinition = "TIMESTAMP")
	private LocalDateTime logTime;

	protected Log() {
//		logTime = DateTime.now();
		logTime = LocalDateTime.now();
	}

	public LogLevel getLogLevel() {
		return logLevel;
	}

	public void setLogLevel(LogLevel logLevel) {
		this.logLevel = logLevel;
	}

	public LocalDateTime getActivityTime() {
		return logTime;
	}

	public void setActivityTime(LocalDateTime activityTime) {
		this.logTime = activityTime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
}
