    package org.uberapp.slitprojectspring.utils;

    import org.springframework.stereotype.Service;
    import org.uberapp.slitprojectspring.model.Property;
    import org.w3c.dom.stylesheets.LinkStyle;

    import java.util.List;


    @Service
    public class SortHelper {







        public   List<Property> sortProperties(  List<Property> properties)
        {

            int n = properties.size();

            for (int i = 1; i < n; i++) {
                Property key = properties.get(i);
                int j = i - 1;


                while (j >= 0 && properties.get(j).getValue() > key.getValue()) {
                    properties.set(j + 1, properties.get(j));
                    j--;
                }
                properties.set(j + 1, key);
            }

            return properties;




        }


    }
