package omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AppraisedPriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BasePriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.ClosingPriceTradingInThePreOpeningMarketField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.DesignationField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.DisclosingDataTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.HighestOrderPriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.LotSizesField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.LowerLimitPriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.LowestOrderPriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.NumberOfListedSharesField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.ParValueTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.RightsTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.UpperLimitPriceField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesEquitiesChangesOfBatchDataMessage message from the SecuritiesC protocol.
 *
 * <p>Equities Changes of Batch data. Mid-day updates to issue-level batch reference fields.</p>
 */
public final class SecuritiesEquitiesChangesOfBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 124;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Equities Changes Of Batch Data Message";

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     */
    private final DisclosingDataTypeCodeField disclosingDataTypeCode = new DisclosingDataTypeCodeField();

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     */
    private final BasePriceField basePrice = new BasePriceField();

    /**
     * A price adding up the price limit to the base price.
     */
    private final UpperLimitPriceField upperLimitPrice = new UpperLimitPriceField();

    /**
     * A price subtracting the price limit from the base price.
     */
    private final LowerLimitPriceField lowerLimitPrice = new LowerLimitPriceField();

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     */
    private final AppraisedPriceField appraisedPrice = new AppraisedPriceField();

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     */
    private final HighestOrderPriceField highestOrderPrice = new HighestOrderPriceField();

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     */
    private final LowestOrderPriceField lowestOrderPrice = new LowestOrderPriceField();

    /**
     * When a company implements a right/bonus issue or an issue is suspended in the long-term, such issue will use an opening price as a base price instead of closing price. Y/N refers to yes/no to this dec.
     */
    private final TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice = new TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField();

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     */
    private final RightsTypeCodeField rightsTypeCode = new RightsTypeCodeField();

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     */
    private final ParValueTypeCodeField parValueTypeCode = new ParValueTypeCodeField();

    /**
     * A lot size is an unit of a quote for a financial issue traded on an exchange. The quotes should be submitted with integer multiples.
     */
    private final LotSizesField lotSizes = new LotSizesField();

    /**
     * Number of listed shares.
     */
    private final NumberOfListedSharesField numberOfListedShares = new NumberOfListedSharesField();

    /**
     * Information whether it is a designated issue for administration, liquidation trade, feverish issue in the short-term and issue with super low liquidity.
     */
    private final DesignationField designation = new DesignationField();

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     */
    private final ClosingPriceTradingInThePreOpeningMarketField closingPriceTradingInThePreOpeningMarket = new ClosingPriceTradingInThePreOpeningMarketField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(boardId, isinCode, aDesignatedNumberForAnIssue, disclosingDataTypeCode, basePrice, upperLimitPrice, lowerLimitPrice, appraisedPrice, highestOrderPrice, lowestOrderPrice, typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice, rightsTypeCode, parValueTypeCode, lotSizes, numberOfListedShares, designation, closingPriceTradingInThePreOpeningMarket, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * @return the BoardId field
     */
    public BoardIdField boardId() {
        return boardId;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * @return the DisclosingDataTypeCode field
     */
    public DisclosingDataTypeCodeField disclosingDataTypeCode() {
        return disclosingDataTypeCode;
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * @return the BasePrice field
     */
    public BasePriceField basePrice() {
        return basePrice;
    }

    /**
     * A price adding up the price limit to the base price.
     *
     * @return the UpperLimitPrice field
     */
    public UpperLimitPriceField upperLimitPrice() {
        return upperLimitPrice;
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * @return the LowerLimitPrice field
     */
    public LowerLimitPriceField lowerLimitPrice() {
        return lowerLimitPrice;
    }

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     *
     * @return the AppraisedPrice field
     */
    public AppraisedPriceField appraisedPrice() {
        return appraisedPrice;
    }

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     *
     * @return the HighestOrderPrice field
     */
    public HighestOrderPriceField highestOrderPrice() {
        return highestOrderPrice;
    }

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     *
     * @return the LowestOrderPrice field
     */
    public LowestOrderPriceField lowestOrderPrice() {
        return lowestOrderPrice;
    }

    /**
     * When a company implements a right/bonus issue or an issue is suspended in the long-term, such issue will use an opening price as a base price instead of closing price. Y/N refers to yes/no to this dec.
     *
     * @return the TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice field
     */
    public TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
        return typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice;
    }

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     *
     * @return the RightsTypeCode field
     */
    public RightsTypeCodeField rightsTypeCode() {
        return rightsTypeCode;
    }

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     *
     * @return the ParValueTypeCode field
     */
    public ParValueTypeCodeField parValueTypeCode() {
        return parValueTypeCode;
    }

    /**
     * A lot size is an unit of a quote for a financial issue traded on an exchange. The quotes should be submitted with integer multiples.
     *
     * @return the LotSizes field
     */
    public LotSizesField lotSizes() {
        return lotSizes;
    }

    /**
     * Number of listed shares.
     *
     * @return the NumberOfListedShares field
     */
    public NumberOfListedSharesField numberOfListedShares() {
        return numberOfListedShares;
    }

    /**
     * Information whether it is a designated issue for administration, liquidation trade, feverish issue in the short-term and issue with super low liquidity.
     *
     * @return the Designation field
     */
    public DesignationField designation() {
        return designation;
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the ClosingPriceTradingInThePreOpeningMarket field
     */
    public ClosingPriceTradingInThePreOpeningMarketField closingPriceTradingInThePreOpeningMarket() {
        return closingPriceTradingInThePreOpeningMarket;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!disclosingDataTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosingDataTypeCodeField.BYTE_LENGTH;
        if (!basePrice.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceField.BYTE_LENGTH;
        if (!upperLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitPriceField.BYTE_LENGTH;
        if (!lowerLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitPriceField.BYTE_LENGTH;
        if (!appraisedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AppraisedPriceField.BYTE_LENGTH;
        if (!highestOrderPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighestOrderPriceField.BYTE_LENGTH;
        if (!lowestOrderPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowestOrderPriceField.BYTE_LENGTH;
        if (!typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField.BYTE_LENGTH;
        if (!rightsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RightsTypeCodeField.BYTE_LENGTH;
        if (!parValueTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ParValueTypeCodeField.BYTE_LENGTH;
        if (!lotSizes.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizesField.BYTE_LENGTH;
        if (!numberOfListedShares.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfListedSharesField.BYTE_LENGTH;
        if (!designation.parse(data, cursor)) {
            return false;
        }
        cursor += DesignationField.BYTE_LENGTH;
        if (!closingPriceTradingInThePreOpeningMarket.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceTradingInThePreOpeningMarketField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = boardId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = disclosingDataTypeCode.encode(data, cursor);
        cursor = basePrice.encode(data, cursor);
        cursor = upperLimitPrice.encode(data, cursor);
        cursor = lowerLimitPrice.encode(data, cursor);
        cursor = appraisedPrice.encode(data, cursor);
        cursor = highestOrderPrice.encode(data, cursor);
        cursor = lowestOrderPrice.encode(data, cursor);
        cursor = typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.encode(data, cursor);
        cursor = rightsTypeCode.encode(data, cursor);
        cursor = parValueTypeCode.encode(data, cursor);
        cursor = lotSizes.encode(data, cursor);
        cursor = numberOfListedShares.encode(data, cursor);
        cursor = designation.encode(data, cursor);
        cursor = closingPriceTradingInThePreOpeningMarket.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "BoardId" -> Optional.of(boardId);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "DisclosingDataTypeCode" -> Optional.of(disclosingDataTypeCode);
            case "BasePrice" -> Optional.of(basePrice);
            case "UpperLimitPrice" -> Optional.of(upperLimitPrice);
            case "LowerLimitPrice" -> Optional.of(lowerLimitPrice);
            case "AppraisedPrice" -> Optional.of(appraisedPrice);
            case "HighestOrderPrice" -> Optional.of(highestOrderPrice);
            case "LowestOrderPrice" -> Optional.of(lowestOrderPrice);
            case "TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice" -> Optional.of(typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice);
            case "RightsTypeCode" -> Optional.of(rightsTypeCode);
            case "ParValueTypeCode" -> Optional.of(parValueTypeCode);
            case "LotSizes" -> Optional.of(lotSizes);
            case "NumberOfListedShares" -> Optional.of(numberOfListedShares);
            case "Designation" -> Optional.of(designation);
            case "ClosingPriceTradingInThePreOpeningMarket" -> Optional.of(closingPriceTradingInThePreOpeningMarket);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesEquitiesChangesOfBatchDataMessage message)) {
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
        if (!(other instanceof SecuritiesEquitiesChangesOfBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
