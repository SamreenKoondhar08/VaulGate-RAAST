package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;


import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

public class RoleService {

//	public static Role load(int id) {
//		return HibernateUtil.findById(Role.class, id);
//	}
//
//	public static List<Role> quickFind(String str) {
//		Session session = HibernateUtil.getCurrentSession();
//		Query query = session.createQuery("from Role ent where ent.name like :str or ent.id=:id");
//		query.setParameter("str", HQLBuilder.like(str));
//		try {
//			query.setParameter("id", new Integer(str));
//		} catch (Exception e) {
//			query.setParameter("id", 0);
//		}
//		return query.list();
//	}

//	public static Role findRole(String name) {
//		String query = "from Role r where r.name = :name";
//		Map<String, Object> params = new HashMap<String, Object>(1);
//		params.put("name", name);
//		return (Role) HibernateUtil.findObject(query, params);
//	}
//
//	public static List<Role> allRoles() {
//		return HibernateUtil.find("from " + Role.class.getName(), null);
//	}
//
//	public static List<Role> list(int first, int count) {
//		return HibernateUtil.list(Role.class, first, count);
//	}
//
//	public static List<Role> list(RoleCriteria criteria, int first, int count, String sortProp, boolean isAsc) {
//		Session session = HibernateUtil.getCurrentSession();
//		HQLBuilder builder = new HQLBuilder(session, Role.class);
//		applyRoleCriteria(builder, criteria);
//		builder.addOrder(sortProp, isAsc);
//		Query query = builder.createQuery();
//		query.setFirstResult(first).setMaxResults(count);
//		List<Role> result = query.list();
//		return result;
//	}

//	public static int count() {
//		return HibernateUtil.countAll(Role.class);
//	}

//	public static Long count(RoleCriteria criteria) {
//		Session session = HibernateUtil.getCurrentSession();
//		HQLBuilder builder = new HQLBuilder(session, Role.class, "select count(*)");
//		applyRoleCriteria(builder, criteria);
//		Query query = builder.createQuery();
//		Long result = (Long) query.uniqueResult();
//		return result;
//	}

//	private static void applyRoleCriteria(HQLBuilder builder, RoleCriteria uc) {
//		if (uc == null)
//			return;
//
//		if (uc.name != null) {
//			builder.addClause("and ent.name like :name", "name", "%" + uc.name + "%");
//		}
//
//		if (uc.roleId != null) {
//			builder.addClause("and ent.id = :id", "id", uc.roleId);
//		}
//
//		if (uc.status != null) {
//			builder.addClause("and ent.status = :status", "status", uc.status);
//		}
//	}

	public static class RoleCriteria implements Serializable {
		public String name;
		public Integer roleId;
		public String status;

		@Override
		public String toString() {
			return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
		}
	}
}
