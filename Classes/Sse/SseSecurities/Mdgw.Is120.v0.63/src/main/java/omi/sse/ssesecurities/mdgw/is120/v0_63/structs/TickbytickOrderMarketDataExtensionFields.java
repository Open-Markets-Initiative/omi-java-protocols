package omi.sse.ssesecurities.mdgw.is120.v0_63.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.BasketidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.BidexecinsttypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.BidtranstypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ContractmultiplierField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ExpirationdaysField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ExpiredateField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.FullamounttradeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.InvestornameField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MemberidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MinqtyField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.QuoteidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SecondaryorderidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SettltypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SideField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TickbytickOrderMarketDataExtensionFieldsTotalvaluetradedField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TradercodeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.GroupEntry;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * The TickbytickOrderMarketDataExtensionFields record a message holds.
 *
 * <p>Tick-by-Tick Order Market Data Extension Fields</p>
 */
public final class TickbytickOrderMarketDataExtensionFields implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 139;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TickbytickOrderMarketDataExtensionFields";

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * Order number; for an order deletion, the order number of the deleted order
     */
    private final QuoteidField quoteid = new QuoteidField();

    /**
     * Institution code of the quoting party's trading participant. Blank if the initiator chooses to be anonymous.
     */
    private final MemberidField memberid = new MemberidField();

    /**
     * Quoting trader's Yizhaitong account. Blank if the initiator chooses to be anonymous.
     */
    private final TradercodeField tradercode = new TradercodeField();

    /**
     * Whether the trade is for the full amount
     */
    private final FullamounttradeField fullamounttrade = new FullamounttradeField();

    /**
     * Settlement method
     */
    private final SettltypeField settltype = new SettltypeField();

    /**
     * Conversion ratio (%); 0 if the initiator did not fill in this field
     */
    private final ContractmultiplierField contractmultiplier = new ContractmultiplierField();

    /**
     * Term (days); 0 if the initiator did not fill in this field
     */
    private final ExpirationdaysField expirationdays = new ExpirationdaysField();

    /**
     * Trade value; 0 if the initiator did not fill in this field
     */
    private final TickbytickOrderMarketDataExtensionFieldsTotalvaluetradedField tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded = new TickbytickOrderMarketDataExtensionFieldsTotalvaluetradedField();

    /**
     * Basket information. Positions from the left stand for basket 1 to basket N. For example, to specify baskets 1, 2 and 5, fill in "1100100000000000".
     */
    private final BasketidField basketid = new BasketidField();

    /**
     * Investor name
     */
    private final InvestornameField investorname = new InvestornameField();

    /**
     * Competitive bidding declaration category
     */
    private final BidtranstypeField bidtranstype = new BidtranstypeField();

    /**
     * Competitive bidding declaration method
     */
    private final BidexecinsttypeField bidexecinsttype = new BidexecinsttypeField();

    /**
     * Competitive bidding date: YYYYMMDD
     */
    private final ExpiredateField expiredate = new ExpiredateField();

    /**
     * Order number that the response price declaration corresponds to (that is, the competitive bidding declaration number)
     */
    private final SecondaryorderidField secondaryorderid = new SecondaryorderidField();

    /**
     * Minimum trade quantity, reserved
     */
    private final MinqtyField minqty = new MinqtyField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(side, quoteid, memberid, tradercode, fullamounttrade, settltype, contractmultiplier, expirationdays, tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded, basketid, investorname, bidtranstype, bidexecinsttype, expiredate, secondaryorderid, minqty);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Order number; for an order deletion, the order number of the deleted order
     *
     * @return the Quoteid field
     */
    public QuoteidField quoteid() {
        return quoteid;
    }

    /**
     * Institution code of the quoting party's trading participant. Blank if the initiator chooses to be anonymous.
     *
     * @return the Memberid field
     */
    public MemberidField memberid() {
        return memberid;
    }

    /**
     * Quoting trader's Yizhaitong account. Blank if the initiator chooses to be anonymous.
     *
     * @return the Tradercode field
     */
    public TradercodeField tradercode() {
        return tradercode;
    }

    /**
     * Whether the trade is for the full amount
     *
     * @return the Fullamounttrade field
     */
    public FullamounttradeField fullamounttrade() {
        return fullamounttrade;
    }

    /**
     * Settlement method
     *
     * @return the Settltype field
     */
    public SettltypeField settltype() {
        return settltype;
    }

    /**
     * Conversion ratio (%); 0 if the initiator did not fill in this field
     *
     * @return the Contractmultiplier field
     */
    public ContractmultiplierField contractmultiplier() {
        return contractmultiplier;
    }

    /**
     * Term (days); 0 if the initiator did not fill in this field
     *
     * @return the Expirationdays field
     */
    public ExpirationdaysField expirationdays() {
        return expirationdays;
    }

    /**
     * Trade value; 0 if the initiator did not fill in this field
     *
     * @return the TickbytickOrderMarketDataExtensionFieldsTotalvaluetraded field
     */
    public TickbytickOrderMarketDataExtensionFieldsTotalvaluetradedField tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded() {
        return tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded;
    }

    /**
     * Basket information. Positions from the left stand for basket 1 to basket N. For example, to specify baskets 1, 2 and 5, fill in "1100100000000000".
     *
     * @return the Basketid field
     */
    public BasketidField basketid() {
        return basketid;
    }

    /**
     * Investor name
     *
     * @return the Investorname field
     */
    public InvestornameField investorname() {
        return investorname;
    }

    /**
     * Competitive bidding declaration category
     *
     * @return the Bidtranstype field
     */
    public BidtranstypeField bidtranstype() {
        return bidtranstype;
    }

    /**
     * Competitive bidding declaration method
     *
     * @return the Bidexecinsttype field
     */
    public BidexecinsttypeField bidexecinsttype() {
        return bidexecinsttype;
    }

    /**
     * Competitive bidding date: YYYYMMDD
     *
     * @return the Expiredate field
     */
    public ExpiredateField expiredate() {
        return expiredate;
    }

    /**
     * Order number that the response price declaration corresponds to (that is, the competitive bidding declaration number)
     *
     * @return the Secondaryorderid field
     */
    public SecondaryorderidField secondaryorderid() {
        return secondaryorderid;
    }

    /**
     * Minimum trade quantity, reserved
     *
     * @return the Minqty field
     */
    public MinqtyField minqty() {
        return minqty;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!quoteid.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteidField.BYTE_LENGTH;
        if (!memberid.parse(data, cursor)) {
            return false;
        }
        cursor += MemberidField.BYTE_LENGTH;
        if (!tradercode.parse(data, cursor)) {
            return false;
        }
        cursor += TradercodeField.BYTE_LENGTH;
        if (!fullamounttrade.parse(data, cursor)) {
            return false;
        }
        cursor += FullamounttradeField.BYTE_LENGTH;
        if (!settltype.parse(data, cursor)) {
            return false;
        }
        cursor += SettltypeField.BYTE_LENGTH;
        if (!contractmultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += ContractmultiplierField.BYTE_LENGTH;
        if (!expirationdays.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationdaysField.BYTE_LENGTH;
        if (!tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded.parse(data, cursor)) {
            return false;
        }
        cursor += TickbytickOrderMarketDataExtensionFieldsTotalvaluetradedField.BYTE_LENGTH;
        if (!basketid.parse(data, cursor)) {
            return false;
        }
        cursor += BasketidField.BYTE_LENGTH;
        if (!investorname.parse(data, cursor)) {
            return false;
        }
        cursor += InvestornameField.BYTE_LENGTH;
        if (!bidtranstype.parse(data, cursor)) {
            return false;
        }
        cursor += BidtranstypeField.BYTE_LENGTH;
        if (!bidexecinsttype.parse(data, cursor)) {
            return false;
        }
        cursor += BidexecinsttypeField.BYTE_LENGTH;
        if (!expiredate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiredateField.BYTE_LENGTH;
        if (!secondaryorderid.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryorderidField.BYTE_LENGTH;
        return minqty.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = side.encode(data, cursor);
        cursor = quoteid.encode(data, cursor);
        cursor = memberid.encode(data, cursor);
        cursor = tradercode.encode(data, cursor);
        cursor = fullamounttrade.encode(data, cursor);
        cursor = settltype.encode(data, cursor);
        cursor = contractmultiplier.encode(data, cursor);
        cursor = expirationdays.encode(data, cursor);
        cursor = tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded.encode(data, cursor);
        cursor = basketid.encode(data, cursor);
        cursor = investorname.encode(data, cursor);
        cursor = bidtranstype.encode(data, cursor);
        cursor = bidexecinsttype.encode(data, cursor);
        cursor = expiredate.encode(data, cursor);
        cursor = secondaryorderid.encode(data, cursor);
        cursor = minqty.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "Side" -> Optional.of(side);
            case "Quoteid" -> Optional.of(quoteid);
            case "Memberid" -> Optional.of(memberid);
            case "Tradercode" -> Optional.of(tradercode);
            case "Fullamounttrade" -> Optional.of(fullamounttrade);
            case "Settltype" -> Optional.of(settltype);
            case "Contractmultiplier" -> Optional.of(contractmultiplier);
            case "Expirationdays" -> Optional.of(expirationdays);
            case "TickbytickOrderMarketDataExtensionFieldsTotalvaluetraded" -> Optional.of(tickbytickOrderMarketDataExtensionFieldsTotalvaluetraded);
            case "Basketid" -> Optional.of(basketid);
            case "Investorname" -> Optional.of(investorname);
            case "Bidtranstype" -> Optional.of(bidtranstype);
            case "Bidexecinsttype" -> Optional.of(bidexecinsttype);
            case "Expiredate" -> Optional.of(expiredate);
            case "Secondaryorderid" -> Optional.of(secondaryorderid);
            case "Minqty" -> Optional.of(minqty);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TickbytickOrderMarketDataExtensionFields message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof TickbytickOrderMarketDataExtensionFields message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
