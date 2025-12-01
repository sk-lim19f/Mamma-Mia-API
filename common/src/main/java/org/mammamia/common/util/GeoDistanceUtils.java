package org.mammamia.common.util;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.NumberTemplate;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class GeoDistanceUtils {

    public static final double EARTH_RADIUS_M = 6371000.0;

    public static double haversineMeters(
        double latitude1,
        double longitude1,
        double latitude2,
        double longitude2
    ) {
        double deltaLatRad = Math.toRadians(latitude2 - latitude1);
        double deltaLonRad = Math.toRadians(longitude2 - longitude1);

        double haversine = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2) +
            Math.cos(Math.toRadians(latitude1)) * Math.cos(Math.toRadians(latitude2)) *
                Math.sin(deltaLonRad / 2) * Math.sin(deltaLonRad / 2);

        haversine = Math.min(1.0, Math.max(0.0, haversine));
        double c = 2 * Math.atan2(Math.sqrt(haversine), Math.sqrt(1 - haversine));
        return EARTH_RADIUS_M * c;
    }

    public static NumberTemplate<Double> haversineMetersExpr(
        NumberPath<Double> columnLatitude,
        NumberPath<Double> columnLongitude,
        double latitude,
        double longitude
    ) {
        return Expressions.numberTemplate(
            Double.class,
            "({0} * 2 * asin(sqrt(power(sin(radians({1} - {2}) / 2), 2) " +
                "+ cos(radians({1})) * cos(radians({2})) * power(sin(radians({3} - {4}) / 2), 2))))",
            EARTH_RADIUS_M, columnLatitude, Expressions.constant(latitude), columnLongitude, Expressions.constant(longitude)
        );
    }

    public static NumberTemplate<Double> haversineMetersExpr(
        NumberPath<Double> columnLatitude1,
        NumberPath<Double> columnLongitude1,
        NumberPath<Double> columnLatitude2,
        NumberPath<Double> columnLongitude2
    ) {
        return Expressions.numberTemplate(
            Double.class,
            "({0} * 2 * asin(sqrt(power(sin(radians({1} - {2}) / 2), 2) " +
                "+ cos(radians({1})) * cos(radians({2})) * power(sin(radians({3} - {4}) / 2), 2))))",
            EARTH_RADIUS_M, columnLatitude1, columnLatitude2, columnLongitude1, columnLongitude2
        );
    }

    public static BooleanExpression withinBoundingBox(NumberPath<Double> colLat,
                                                      NumberPath<Double> colLon,
                                                      double userLat,
                                                      double userLon,
                                                      double radiusMeters) {
        double degLat = radiusMeters / 111_000.0;
        double degLon = radiusMeters / (111_000.0 * Math.cos(Math.toRadians(userLat)));
        return colLat.between(userLat - degLat, userLat + degLat)
            .and(colLon.between(userLon - degLon, userLon + degLon));
    }
}
