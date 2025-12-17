-- Insert admin user
INSERT INTO user_table (id, email, name, password, role) VALUES
(3, 'admin@gmail.com', 'admin', '123', 'ADMIN');

-- Insert pets
INSERT INTO pet (name, type, breed, age, gender, image_url, is_adopted) VALUES
('Buddy', 'Dog', 'Golden Retriever', 3, 'Male', 'https://petsworld.in/cdn/shop/articles/golden-retriever_7d05df63-fecf-4246-9c76-abd9da09ede3.jpg?v=1730809408', false),
('Mittens', 'Cat', 'Persian', 2, 'Female', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTK8vsARGYINsNNiMeBMZw51FuDzTuOBcJOhg&s', false),
('Charlie', 'Dog', 'Beagle', 4, 'Male', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRDcCi-cRNmZj4YbOD5XziKxtAR77KcxGggRg&s', false),
('Luna', 'Cat', 'Siamese', 1, 'Female', 'https://dogtime.com/wp-content/uploads/sites/12/2011/01/GettyImages-997016774-e1694111248101.jpg', false),
('Rocky', 'Dog', 'Bulldog', 5, 'Male', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQkO_2uyXxNUycXqFsDwzV55INLV5ln-76NNA&s', false),
('Bella', 'Cat', 'Maine Coon', 3, 'Female', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTXlVa89a0aeHVxPbYR_7QFsGVUEiNopEMqMQ&s', false),
('Max', 'Dog', 'Labrador', 2, 'Male', 'https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Labrador_on_Quantock_%282175262184%29.jpg/960px-Labrador_on_Quantock_%282175262184%29.jpg', false),
('Daisy', 'Cat', 'Ragdoll', 4, 'Female', 'https://upload.wikimedia.org/wikipedia/commons/thumb/6/64/Ragdoll_from_Gatil_Ragbelas.jpg/640px-Ragdoll_from_Gatil_Ragbelas.jpg', false);
