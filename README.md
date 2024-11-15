# sPlaytime Eklentisi

![License](https://img.shields.io/badge/License-MIT-blue)

**sPlaytime**, Minecraft sunucunuzda oyuncuların oyun süresini takip etmenizi sağlayan özelleştirilebilir bir eklentidir. Basit komutlarla oyuncuların oyun süresini görüntülemeyi ve yönetmeyi kolaylaştırır.

## Özellikler

- 📊 **Oyuncu Oyun Süresi Görüntüleme**: Oyuncuların toplam oyun sürelerini kolayca görüntüleyin
- 🧑‍🤝‍🧑 **Diğer Oyuncuların Oyun Süresini Görme**: İzinli kullanıcılar başka oyuncuların oyun sürelerine bakabilir
- ⚙️ **Yeniden Yükleme Komutu**: Eklentiyi yeniden başlatmadan yapılandırmayı yenileme

## Komutlar

| Komut                       | Açıklama                         | İzin                        | Varsayılan |
|-----------------------------|----------------------------------|-----------------------------|------------|
| `/playtime`                 | Oyuncunun oyun süresini gösterir | `splaytime.command.pt`      | `true`     |
| `/pt`                       | `/playtime` kısayolu             | `splaytime.command.pt`      | `true`     |
| `/splaytime`                | `/playtime` kısayolu             | `splaytime.command.pt`      | `true`     |
| `/splaytime reset <oyuncu>` | Oyuncunun süresini sıfırlar      | `splaytime.command.pt`      | `true`     |
| `/spt`                      | `/playtime` kısayolu             | `splaytime.command.pt`      | `true`     |
| `/splaytime-reload`         | Eklentiyi yeniden yükler         | `splaytime.command.reload`  | `op`       |

## İzinler

| İzin                          | Açıklama                                   | Varsayılan |
|-------------------------------|--------------------------------------------|------------|
| `splaytime.*`                 | Tüm komutlara ve özelliklere izin verir    | `op`       |
| `splaytime.command.*`         | Tüm komutlar için izin                     | `op`       |
| `splaytime.command.reset`     | `/splaytime reset <oyuncu>` için izin      | `op`       |
| `splaytime.command.reload`    | `/splaytime-reload` komutu izni            | `op`       |
| `splaytime.command.pt`        | `/playtime` komutu izni                    | `true`     |
| `splaytime.command.pt.others` | Başka oyuncuların oyun süresine bakma izni | `true`     |

## Kurulum

1. Son sürümü [Releases](https://github.com/niuren0/sPlaytime/releases) sayfasından indirin.
2. `.jar` dosyasını sunucunuzun `plugins` klasörüne yerleştirin.
3. Sunucuyu yeniden başlatın veya `/splaytime-reload` komutunu kullanarak eklentiyi etkinleştirin.

## Katkı

Katkılarınızı bekliyoruz! Hatalar veya özellik istekleri için bir issue açabilir ya da pull request gönderebilirsiniz.

## Lisans

Bu proje MIT Lisansı altında lisanslanmıştır - daha fazla bilgi için [LICENSE](LICENSE) dosyasına bakın.