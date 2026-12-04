package omi.bmv.bmvmarketdata.product25.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.IndustryField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.IsinField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.IssuingCompanyField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.NumberOfTheInstrumentField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.RatingField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.ReferenceDateField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.ReferenceField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.ReferencePriceField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.SeriesField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.SubIndustryField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.SubSectorField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.TradingCompanyField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.fields.TypeOfValueField;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product25.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogSentForInstrumentsBelongingToMutualFundsMessage message from the Product25 protocol.
 *
 * <p>Catalogue sent for instrument pertaining to the investment companies.</p>
 */
public final class CatalogSentForInstrumentsBelongingToMutualFundsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To Mutual Funds Message";

    /**
     * Sole code throughout the life of the instrument
     */
    private final NumberOfTheInstrumentField numberOfTheInstrument = new NumberOfTheInstrumentField();

    /**
     * M-BMV
     */
    private final OriginField origin = new OriginField();

    /**
     * Code of the Type Value
     */
    private final TypeOfValueField typeOfValue = new TypeOfValueField();

    /**
     * Code of the issuing Company
     */
    private final IssuingCompanyField issuingCompany = new IssuingCompanyField();

    /**
     * Code of the Series
     */
    private final SeriesField series = new SeriesField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SectorField sector = new SectorField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SubSectorField subSector = new SubSectorField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final IndustryField industry = new IndustryField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SubIndustryField subIndustry = new SubIndustryField();

    /**
     * Code of the trading company of the investment fund
     */
    private final TradingCompanyField tradingCompany = new TradingCompanyField();

    /**
     * Last reference price or rate
     */
    private final ReferencePriceField referencePrice = new ReferencePriceField();

    /**
     * Last reference date
     */
    private final ReferenceDateField referenceDate = new ReferenceDateField();

    /**
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     */
    private final ReferenceField reference = new ReferenceField();

    /**
     * ISIN Code of the instrument
     */
    private final IsinField isin = new IsinField();

    /**
     * Rating
     */
    private final RatingField rating = new RatingField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfTheInstrument, origin, typeOfValue, issuingCompany, series, sector, subSector, industry, subIndustry, tradingCompany, referencePrice, referenceDate, reference, isin, rating);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sole code throughout the life of the instrument
     *
     * @return the NumberOfTheInstrument field
     */
    public NumberOfTheInstrumentField numberOfTheInstrument() {
        return numberOfTheInstrument;
    }

    /**
     * M-BMV
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Code of the Type Value
     *
     * @return the TypeOfValue field
     */
    public TypeOfValueField typeOfValue() {
        return typeOfValue;
    }

    /**
     * Code of the issuing Company
     *
     * @return the IssuingCompany field
     */
    public IssuingCompanyField issuingCompany() {
        return issuingCompany;
    }

    /**
     * Code of the Series
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the Sector field
     */
    public SectorField sector() {
        return sector;
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the SubSector field
     */
    public SubSectorField subSector() {
        return subSector;
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the Industry field
     */
    public IndustryField industry() {
        return industry;
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the SubIndustry field
     */
    public SubIndustryField subIndustry() {
        return subIndustry;
    }

    /**
     * Code of the trading company of the investment fund
     *
     * @return the TradingCompany field
     */
    public TradingCompanyField tradingCompany() {
        return tradingCompany;
    }

    /**
     * Last reference price or rate
     *
     * @return the ReferencePrice field
     */
    public ReferencePriceField referencePrice() {
        return referencePrice;
    }

    /**
     * Last reference date
     *
     * @return the ReferenceDate field
     */
    public ReferenceDateField referenceDate() {
        return referenceDate;
    }

    /**
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     *
     * @return the Reference field
     */
    public ReferenceField reference() {
        return reference;
    }

    /**
     * ISIN Code of the instrument
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * Rating
     *
     * @return the Rating field
     */
    public RatingField rating() {
        return rating;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!numberOfTheInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTheInstrumentField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!typeOfValue.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfValueField.BYTE_LENGTH;
        if (!issuingCompany.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingCompanyField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!sector.parse(data, cursor)) {
            return false;
        }
        cursor += SectorField.BYTE_LENGTH;
        if (!subSector.parse(data, cursor)) {
            return false;
        }
        cursor += SubSectorField.BYTE_LENGTH;
        if (!industry.parse(data, cursor)) {
            return false;
        }
        cursor += IndustryField.BYTE_LENGTH;
        if (!subIndustry.parse(data, cursor)) {
            return false;
        }
        cursor += SubIndustryField.BYTE_LENGTH;
        if (!tradingCompany.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCompanyField.BYTE_LENGTH;
        if (!referencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceField.BYTE_LENGTH;
        if (!referenceDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceDateField.BYTE_LENGTH;
        if (!reference.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        return rating.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = numberOfTheInstrument.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = typeOfValue.encode(data, cursor);
        cursor = issuingCompany.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = sector.encode(data, cursor);
        cursor = subSector.encode(data, cursor);
        cursor = industry.encode(data, cursor);
        cursor = subIndustry.encode(data, cursor);
        cursor = tradingCompany.encode(data, cursor);
        cursor = referencePrice.encode(data, cursor);
        cursor = referenceDate.encode(data, cursor);
        cursor = reference.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = rating.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "NumberOfTheInstrument" -> Optional.of(numberOfTheInstrument);
            case "Origin" -> Optional.of(origin);
            case "TypeOfValue" -> Optional.of(typeOfValue);
            case "IssuingCompany" -> Optional.of(issuingCompany);
            case "Series" -> Optional.of(series);
            case "Sector" -> Optional.of(sector);
            case "SubSector" -> Optional.of(subSector);
            case "Industry" -> Optional.of(industry);
            case "SubIndustry" -> Optional.of(subIndustry);
            case "TradingCompany" -> Optional.of(tradingCompany);
            case "ReferencePrice" -> Optional.of(referencePrice);
            case "ReferenceDate" -> Optional.of(referenceDate);
            case "Reference" -> Optional.of(reference);
            case "Isin" -> Optional.of(isin);
            case "Rating" -> Optional.of(rating);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CatalogSentForInstrumentsBelongingToMutualFundsMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogSentForInstrumentsBelongingToMutualFundsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
