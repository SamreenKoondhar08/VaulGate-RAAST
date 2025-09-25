package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;


import java.io.Serializable;

public class PermissionService {

//	public static List<Permission> list(PermissionCriteria criteria, int first, int count, String sortProp, boolean isAsc) {
//		Session session = HibernateUtil.getCurrentSession();
//		HQLBuilder builder = new HQLBuilder(session, Permission.class);
//		applyUserCriteria(builder, criteria);
//		builder.addOrder(sortProp, isAsc);
//		Query query = builder.createQuery();
//		query.setFirstResult(first).setMaxResults(count);
//		List<Permission> result = query.list();
//		return result;
//	}

//	public static List<Permission> list(int first, int count) {
//		return HibernateUtil.list(Permission.class, first, count, null, true);
//	}

//	public static List<Permission> list() {
//		return HibernateUtil.list(Permission.class);
//	}

//	public static Long count(PermissionCriteria criteria) {
//		Session session = HibernateUtil.getCurrentSession();
//		HQLBuilder builder = new HQLBuilder(session, Permission.class, "select count(*)");
//		applyUserCriteria(builder, criteria);
//		Query query = builder.createQuery();
//		Long result = (Long) query.uniqueResult();
//		return result;
//	}

//	public static int count() {
//		return HibernateUtil.countAll(Permission.class);
//	}

//	private static void applyUserCriteria(HQLBuilder builder, PermissionCriteria uc) {
//		if (uc == null)
//			return;
//		if (uc.code != null) {
//			builder.addClause("and ent.code like :code", "code", "%" + uc.code + "%");
//		}
//		if (uc.name != null) {
//			builder.addClause("and ent.name like :name", "name", "%" + uc.name + "%");
//		}
//		if (uc.description != null) {
//			builder.addClause("and ent.description like :description", "description", "%" + uc.description + "%");
//		}
//	}

	public static class PermissionCriteria implements Serializable {
		public String code;
		public String name;
		public String description;

		public PermissionCriteria() {
		}

		public String getCode() {
			return code;
		}

		public void setCode(String code) {
			this.code = code;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}
	}

}
